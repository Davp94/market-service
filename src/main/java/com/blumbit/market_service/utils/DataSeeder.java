package com.blumbit.market_service.utils;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.blumbit.market_service.entities.Almacen;
import com.blumbit.market_service.entities.AlmacenProducto;
import com.blumbit.market_service.entities.Categoria;
import com.blumbit.market_service.entities.Cliente;
import com.blumbit.market_service.entities.Compra;
import com.blumbit.market_service.entities.DetalleCompra;
import com.blumbit.market_service.entities.Permiso;
import com.blumbit.market_service.entities.Producto;
import com.blumbit.market_service.entities.Proveedor;
import com.blumbit.market_service.entities.Rol;
import com.blumbit.market_service.entities.RolUsuario;
import com.blumbit.market_service.entities.Sucursal;
import com.blumbit.market_service.entities.SucursalUsuario;
import com.blumbit.market_service.entities.Usuario;
import com.blumbit.market_service.repository.AlmacenProductoRepository;
import com.blumbit.market_service.repository.AlmacenRepository;
import com.blumbit.market_service.repository.CategoriaRepository;
import com.blumbit.market_service.repository.ClienteRepository;
import com.blumbit.market_service.repository.CompraRepository;
import com.blumbit.market_service.repository.DetalleCompraRepository;
import com.blumbit.market_service.repository.PermisoRepository;
import com.blumbit.market_service.repository.ProductoRepository;
import com.blumbit.market_service.repository.ProveedorRepository;
import com.blumbit.market_service.repository.RolRepository;
import com.blumbit.market_service.repository.RolUsuarioRepository;
import com.blumbit.market_service.repository.SucursalRepository;
import com.blumbit.market_service.repository.SucursalUsuarioRepository;
import com.blumbit.market_service.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class DataSeeder implements ApplicationRunner {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PermisoRepository permisoRepository;
    private final RolUsuarioRepository rolUsuarioRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final PasswordEncoder passwordEncoder;
    private final ClienteRepository clienteRepository;
    private final ProveedorRepository proveedorRepository;
    private final SucursalRepository sucursalRepository;
    private final AlmacenRepository almacenRepository;
    private final AlmacenProductoRepository almacenProductoRepository;
    private final CompraRepository compraRepository;
    private final DetalleCompraRepository detalleCompraRepository;
    private final SucursalUsuarioRepository sucursalUsuarioRepository;

    private static final int PRODUCT_TARGET_COUNT = 10_000;
    private static final int CLIENTE_TARGET_COUNT = 100;
    private static final int PROVEEDOR_TARGET_COUNT = 50;
    private static final int COMPRA_TARGET_COUNT = 50;
    private static final int INVENTARIO_SEED_PRODUCT_LIMIT = 100;

    private static final List<CategoriaSeed> CATEGORIAS_SEED = List.of(
        new CategoriaSeed("Alimentos", "Alimentos y productos de despensa"),
        new CategoriaSeed("Bebidas", "Bebidas frías y calientes"),
        new CategoriaSeed("Limpieza", "Productos de limpieza para el hogar"),
        new CategoriaSeed("Cuidado personal", "Higiene y cuidado personal"),
        new CategoriaSeed("Hogar", "Artículos y accesorios para el hogar"),
        new CategoriaSeed("Electrónica", "Accesorios y productos electrónicos"),
        new CategoriaSeed("Ropa", "Prendas de vestir y accesorios"),
        new CategoriaSeed("Ferretería", "Herramientas y materiales"),
        new CategoriaSeed("Mascotas", "Alimentos y accesorios para mascotas"),
        new CategoriaSeed("Papelería", "Útiles escolares y de oficina")
    );

    private static final List<SucursalSeed> SUCURSALES_SEED = List.of(
        new SucursalSeed("Casa Central", "Av. Principal #123", "70012345", "La Paz"),
        new SucursalSeed("Sucursal Norte", "Av. Norte #456", "70023456", "Santa Cruz"),
        new SucursalSeed("Sucursal Centro", "Calle Centro #789", "70034567", "Cochabamba"),
        new SucursalSeed("Sucursal Sur", "Av. Sur #321", "70045678", "Sucre")
    );

    private static final List<String> UNIDADES_MEDIDA =
        List.of("unidad", "kg", "litro", "paquete", "caja");

    private static final List<String> MARCAS =
        List.of("Andes", "Del Valle", "Natura", "Buen Día", "Sol");

    @Value("${application.seeder.password:ChangeMe123!}")
    private String seedPassword;

    @Override
    public void run(ApplicationArguments args) {
        List<String> actions = List.of("crear", "actualizar", "listar", "eliminar");
        List<String> subjects = List.of("usuarios", "roles", "permisos", "productos",
            "categorias", "compras", "ventas", "inventario", "sucursales", "almacenes",
            "clientes", "proveedores");
        Map<String, Set<String>> roleSubjects = new LinkedHashMap<>();
        roleSubjects.put("admin", Set.copyOf(subjects));
        roleSubjects.put("rrhh", Set.of("usuarios", "roles", "permisos"));
        roleSubjects.put("ventas", Set.of("ventas", "clientes"));
        roleSubjects.put("inventario", Set.of(
            "sucursales", "almacenes", "inventario", "productos", "compras", "proveedores"));

        List<Permiso> permisos = seedPermissions(actions, subjects);
        Map<String, Rol> roles = seedRoles(roleSubjects, permisos);
        Map<String, Usuario> usuarios = seedUsers(roles);
        List<Categoria> categorias = seedCategorias();
        List<Producto> productos = seedProductos(categorias);
        List<Sucursal> sucursales = seedSucursales();
        List<Almacen> almacenes = seedAlmacenes(sucursales);
        seedSucursalUsuarios(roles, usuarios, sucursales);
        List<Proveedor> proveedores = seedProveedores();
        seedClientes();
        seedAlmacenProductos(almacenes, productos);
        seedCompras(proveedores, usuarios, almacenes, productos);
    }

    private List<Permiso> seedPermissions(List<String> actions, List<String> subjects) {
        Map<String, Permiso> existingPermissions = permisoRepository.findAll().stream()
            .collect(Collectors.toMap(
                this::permissionKey,
                Function.identity(),
                (existing, duplicate) -> existing));
        List<Permiso> newPermissions = new ArrayList<>();

        for (String subject : subjects) {
            for (String action : actions) {
                String key = permissionKey(subject, action);
                if (!existingPermissions.containsKey(key)) {
                    newPermissions.add(new Permiso(
                        null,
                        action + " " + subject,
                        "Permite " + action + " " + subject,
                        subject,
                        action,
                        new HashSet<>()));
                }
            }
        }

        permisoRepository.saveAll(newPermissions);
        return permisoRepository.findAll();
    }

    private Map<String, Rol> seedRoles(
        Map<String, Set<String>> roleSubjects,
        List<Permiso> permisos
    ) {
        Map<String, Rol> roles = rolRepository.findAll().stream()
            .collect(Collectors.toMap(
                rol -> rol.getNombres().toLowerCase(Locale.ROOT),
                Function.identity(),
                (existing, duplicate) -> existing));

        for (Map.Entry<String, Set<String>> roleEntry : roleSubjects.entrySet()) {
            String roleName = roleEntry.getKey();
            Rol rol = roles.computeIfAbsent(roleName, name -> {
                Rol newRole = new Rol();
                newRole.setNombres(name);
                newRole.setDescripcion("Rol " + name);
                newRole.setPermisos(new HashSet<>());
                return newRole;
            });
            Set<Permiso> rolePermissions = permisos.stream()
                .filter(permiso -> roleEntry.getValue().contains(permiso.getSubject()))
                .collect(Collectors.toSet());
            rol.setPermisos(rolePermissions);
            roles.put(roleName, rolRepository.save(rol));
        }

        return roles;
    }

    private Map<String, Usuario> seedUsers(Map<String, Rol> roles) {
        Faker faker = new Faker(new Locale("es"), new Random(2026));
        Map<String, Usuario> usuarios = new LinkedHashMap<>();
        for (String roleName : List.of("admin", "rrhh", "ventas", "inventario")) {
            String email = roleName + "@market-service.local";
            Usuario usuario = usuarioRepository.findByCorreo(email)
                .orElseGet(() -> usuarioRepository.save(new Usuario(
                    null,
                    faker.name().fullName(),
                    email,
                    passwordEncoder.encode(seedPassword),
                    new ArrayList<>(),
                    new ArrayList<>())));

            Rol rol = roles.get(roleName);
            if (!rolUsuarioRepository.existsByUsuario_IdAndRol_Id(usuario.getId(), rol.getId())) {
                rolUsuarioRepository.save(new RolUsuario(
                    null,
                    Instant.now(),
                    true,
                    usuario,
                    rol));
            }
            usuarios.put(roleName, usuario);
        }
        return usuarios;
    }

    private List<Categoria> seedCategorias() {
        Map<String, Categoria> categoriasByName = categoriaRepository.findAll().stream()
            .collect(Collectors.toMap(
                categoria -> categoria.getNombre().toLowerCase(Locale.ROOT),
                Function.identity(),
                (existing, duplicate) -> existing));
        List<Categoria> newCategorias = new ArrayList<>();

        for (CategoriaSeed seed : CATEGORIAS_SEED) {
            String key = seed.nombre().toLowerCase(Locale.ROOT);
            if (!categoriasByName.containsKey(key)) {
                Categoria categoria = new Categoria();
                categoria.setNombre(seed.nombre());
                categoria.setDescripcion(seed.descripcion());
                categoriasByName.put(key, categoria);
                newCategorias.add(categoria);
            }
        }

        categoriaRepository.saveAll(newCategorias);
        return CATEGORIAS_SEED.stream()
            .map(seed -> categoriasByName.get(seed.nombre().toLowerCase(Locale.ROOT)))
            .toList();
    }

    private List<Producto> seedProductos(List<Categoria> categorias) {
        long existingProductCount = productoRepository.count();
        int productsToCreate = (int) Math.max(0, PRODUCT_TARGET_COUNT - existingProductCount);
        if (productsToCreate == 0) {
            return productoRepository.findAll();
        }

        Faker faker = new Faker(new Locale("es"), new Random(2026));
        Random random = new Random(2026);
        LocalDateTime now = LocalDateTime.now();
        List<Producto> productos = new ArrayList<>(productsToCreate);

        for (int i = 0; i < productsToCreate; i++) {
            long productNumber = existingProductCount + i + 1;
            String codigoBarra = "779" + String.format(Locale.ROOT, "%010d", productNumber);
            Producto producto = new Producto();
            producto.setNombre(faker.commerce().productName() + " " + productNumber);
            producto.setDescripcion(faker.lorem().sentence());
            producto.setCodigoBarra(codigoBarra);
            producto.setUnidadMedida(UNIDADES_MEDIDA.get(random.nextInt(UNIDADES_MEDIDA.size())));
            producto.setMarca(MARCAS.get(random.nextInt(MARCAS.size())));
            producto.setCategoria(categorias.get(i % categorias.size()));
            producto.setPrecioVentaActual(
                BigDecimal.valueOf(random.nextInt(100, 100_000), 2));
            producto.setStockMinimo(random.nextInt(1, 51));
            producto.setImagen(null);
            producto.setEstado(random.nextInt(100) >= 5);
            producto.setFechaRegistro(now.minusDays(random.nextInt(0, 1_001)));
            productos.add(producto);
        }

        productoRepository.saveAll(productos);
        return productos;
    }

    private List<Sucursal> seedSucursales() {
        Map<String, Sucursal> sucursalesByName = sucursalRepository.findAll().stream()
            .collect(Collectors.toMap(
                sucursal -> sucursal.getNombre().toLowerCase(Locale.ROOT),
                Function.identity(),
                (existing, duplicate) -> existing));
        List<Sucursal> newSucursales = new ArrayList<>();

        for (SucursalSeed seed : SUCURSALES_SEED) {
            String key = seed.nombre().toLowerCase(Locale.ROOT);
            if (!sucursalesByName.containsKey(key)) {
                Sucursal sucursal = new Sucursal();
                sucursal.setNombre(seed.nombre());
                sucursal.setDireccion(seed.direccion());
                sucursal.setTelefono(seed.telefono());
                sucursal.setCiudad(seed.ciudad());
                sucursalesByName.put(key, sucursal);
                newSucursales.add(sucursal);
            }
        }

        sucursalRepository.saveAll(newSucursales);
        return SUCURSALES_SEED.stream()
            .map(seed -> sucursalesByName.get(seed.nombre().toLowerCase(Locale.ROOT)))
            .toList();
    }

    private List<Almacen> seedAlmacenes(List<Sucursal> sucursales) {
        Map<String, Almacen> almacenesByCodigo = almacenRepository.findAll().stream()
            .filter(almacen -> almacen.getCodigo() != null)
            .collect(Collectors.toMap(
                almacen -> almacen.getCodigo().toLowerCase(Locale.ROOT),
                Function.identity(),
                (existing, duplicate) -> existing));
        List<Almacen> result = new ArrayList<>();
        List<Almacen> newAlmacenes = new ArrayList<>();

        for (int i = 0; i < sucursales.size(); i++) {
            Sucursal sucursal = sucursales.get(i);
            String suffix = String.format(Locale.ROOT, "%02d", i + 1);

            Almacen principal = findOrCreateAlmacen(
                almacenesByCodigo,
                newAlmacenes,
                "ALM-P-" + suffix,
                "Almacén Principal " + sucursal.getNombre(),
                "Almacén principal de " + sucursal.getNombre(),
                sucursal);
            result.add(principal);

            Almacen secundario = findOrCreateAlmacen(
                almacenesByCodigo,
                newAlmacenes,
                "ALM-S-" + suffix,
                "Almacén Secundario " + sucursal.getNombre(),
                "Almacén secundario de " + sucursal.getNombre(),
                sucursal);
            result.add(secundario);
        }

        almacenRepository.saveAll(newAlmacenes);
        return result;
    }

    private Almacen findOrCreateAlmacen(
        Map<String, Almacen> almacenesByCodigo,
        List<Almacen> newAlmacenes,
        String codigo,
        String nombre,
        String descripcion,
        Sucursal sucursal
    ) {
        String key = codigo.toLowerCase(Locale.ROOT);
        Almacen almacen = almacenesByCodigo.get(key);
        if (almacen == null) {
            almacen = new Almacen();
            almacen.setCodigo(codigo);
            almacen.setNombre(nombre);
            almacen.setDescripcion(descripcion);
            almacen.setSucursal(sucursal);
            almacenesByCodigo.put(key, almacen);
            newAlmacenes.add(almacen);
        }
        return almacen;
    }

    private void seedSucursalUsuarios(
        Map<String, Rol> roles,
        Map<String, Usuario> usuarios,
        List<Sucursal> sucursales
    ) {
        if (sucursales.isEmpty()) {
            return;
        }

        Map<String, List<Sucursal>> assignments = new LinkedHashMap<>();
        assignments.put("admin", sucursales);
        assignments.put("inventario", sucursales);
        assignments.put("ventas", List.of(sucursales.get(0)));
        assignments.put("rrhh", List.of(sucursales.get(1 % sucursales.size())));

        for (Map.Entry<String, List<Sucursal>> entry : assignments.entrySet()) {
            String roleName = entry.getKey();
            Usuario usuario = usuarios.get(roleName);
            Rol rol = roles.get(roleName);
            if (usuario == null) {
                continue;
            }

            for (Sucursal sucursal : entry.getValue()) {
                if (!sucursalUsuarioRepository.existsByUsuario_IdAndSucursal_Id(
                        usuario.getId(), sucursal.getId())) {
                    SucursalUsuario sucursalUsuario = new SucursalUsuario();
                    sucursalUsuario.setUsuario(usuario);
                    sucursalUsuario.setSucursal(sucursal);
                    sucursalUsuario.setRol(rol);
                    sucursalUsuarioRepository.save(sucursalUsuario);
                }
            }
        }
    }

    private List<Proveedor> seedProveedores() {
        long existingCount = proveedorRepository.count();
        int toCreate = (int) Math.max(0, PROVEEDOR_TARGET_COUNT - existingCount);
        if (toCreate == 0) {
            return proveedorRepository.findAll();
        }

        Faker faker = new Faker(new Locale("es"), new Random(2027));
        Random random = new Random(2027);
        List<Proveedor> proveedores = new ArrayList<>(toCreate);

        for (int i = 0; i < toCreate; i++) {
            long number = existingCount + i + 1;
            Proveedor proveedor = new Proveedor();
            proveedor.setRazonSocial(truncate(faker.company().name() + " " + number, 255));
            proveedor.setNroIdentificacion("PROV-" + String.format(Locale.ROOT, "%08d", number));
            proveedor.setContacto(truncate(faker.name().fullName(), 100));
            proveedor.setTelefono(truncate(faker.phoneNumber().phoneNumber(), 20));
            proveedor.setCorreo("proveedor" + number + "@market-service.local");
            proveedor.setObservaciones(faker.lorem().sentence());
            proveedor.setEstado(random.nextInt(100) >= 10);
            proveedores.add(proveedor);
        }

        proveedorRepository.saveAll(proveedores);
        return proveedores;
    }

    private void seedClientes() {
        long existingCount = clienteRepository.count();
        int toCreate = (int) Math.max(0, CLIENTE_TARGET_COUNT - existingCount);
        if (toCreate == 0) {
            return;
        }

        Faker faker = new Faker(new Locale("es"), new Random(2028));
        Random random = new Random(2028);
        List<Cliente> clientes = new ArrayList<>(toCreate);

        for (int i = 0; i < toCreate; i++) {
            long number = existingCount + i + 1;
            Cliente cliente = new Cliente();
            cliente.setNombreCompleto(truncate(faker.name().fullName(), 200));
            cliente.setNroIdentificacion("CLI-" + String.format(Locale.ROOT, "%08d", number));
            cliente.setFechaNacimiento(LocalDate.now()
                .minusYears(random.nextInt(18, 71))
                .minusDays(random.nextInt(0, 365)));
            cliente.setTelefono(truncate(faker.phoneNumber().phoneNumber(), 20));
            cliente.setCorreo("cliente" + number + "@market-service.local");
            cliente.setEstado(random.nextInt(100) >= 8);
            clientes.add(cliente);
        }

        clienteRepository.saveAll(clientes);
    }

    private void seedAlmacenProductos(List<Almacen> almacenes, List<Producto> productos) {
        if (almacenes.isEmpty() || productos.isEmpty()) {
            return;
        }

        Random random = new Random(2029);
        int productLimit = Math.min(INVENTARIO_SEED_PRODUCT_LIMIT, productos.size());
        List<AlmacenProducto> inventarios = new ArrayList<>();

        for (Almacen almacen : almacenes) {
            for (int i = 0; i < productLimit; i++) {
                Producto producto = productos.get(i);
                if (almacenProductoRepository
                        .findByAlmacenIdAndProductoId(almacen.getId(), producto.getId())
                        .isPresent()) {
                    continue;
                }

                AlmacenProducto inventario = new AlmacenProducto();
                inventario.setAlmacen(almacen);
                inventario.setProducto(producto);
                inventario.setCantidadActual(random.nextInt(0, 501));
                inventario.setFechaActualizacion(LocalDate.now().minusDays(random.nextInt(0, 91)));
                inventarios.add(inventario);
            }
        }

        almacenProductoRepository.saveAll(inventarios);
    }

    private void seedCompras(
        List<Proveedor> proveedores,
        Map<String, Usuario> usuarios,
        List<Almacen> almacenes,
        List<Producto> productos
    ) {
        if (proveedores.isEmpty() || almacenes.isEmpty() || productos.isEmpty()) {
            return;
        }

        List<Usuario> compradores = new ArrayList<>();
        if (usuarios.get("admin") != null) {
            compradores.add(usuarios.get("admin"));
        }
        if (usuarios.get("inventario") != null) {
            compradores.add(usuarios.get("inventario"));
        }
        if (compradores.isEmpty()) {
            return;
        }

        Faker faker = new Faker(new Locale("es"), new Random(2030));
        Random random = new Random(2030);

        for (int i = 1; i <= COMPRA_TARGET_COUNT; i++) {
            String codigo = String.format(Locale.ROOT, "COMP-SEED-%06d", i);
            if (compraRepository.existsByCodigo(codigo)) {
                continue;
            }

            Compra compra = new Compra();
            compra.setCodigo(codigo);
            compra.setFecha(LocalDateTime.now()
                .minusDays(random.nextInt(0, 181))
                .minusMinutes(random.nextInt(0, 1_440)));
            compra.setProveedor(proveedores.get(random.nextInt(proveedores.size())));
            compra.setUsuario(compradores.get(random.nextInt(compradores.size())));
            compra.setDescuentoTotal(BigDecimal.valueOf(random.nextInt(0, 5_000), 2));
            String estado = random.nextInt(100) < 85 ? "REGISTRADA" : "ANULADA";
            compra.setEstado(estado);
            compra.setDetalle("Compra de reposición generada por seed " + i);
            compra.setObservaciones(faker.lorem().sentence());

            Compra savedCompra = compraRepository.save(compra);
            int detailCount = random.nextInt(1, 5);

            for (int j = 0; j < detailCount; j++) {
                Producto producto = productos.get(random.nextInt(productos.size()));
                Almacen almacen = almacenes.get(random.nextInt(almacenes.size()));
                int cantidad = random.nextInt(1, 21);
                BigDecimal precioUnitario = BigDecimal.valueOf(random.nextInt(100, 100_000), 2);

                DetalleCompra detalle = new DetalleCompra();
                detalle.setCompra(savedCompra);
                detalle.setProducto(producto);
                detalle.setAlmacen(almacen);
                detalle.setCantidad(cantidad);
                detalle.setPrecioUnitarioCompra(precioUnitario);
                detalle.setObservaciones(null);
                detalleCompraRepository.save(detalle);

                if ("REGISTRADA".equals(estado)) {
                    aumentarInventarioSeed(almacen, producto, cantidad);
                }
            }
        }
    }

    private void aumentarInventarioSeed(Almacen almacen, Producto producto, int cantidad) {
        AlmacenProducto inventario = almacenProductoRepository
            .findByAlmacenIdAndProductoId(almacen.getId(), producto.getId())
            .orElseGet(() -> {
                AlmacenProducto nuevo = new AlmacenProducto();
                nuevo.setAlmacen(almacen);
                nuevo.setProducto(producto);
                nuevo.setCantidadActual(0);
                return nuevo;
            });

        int cantidadActual = inventario.getCantidadActual() == null ? 0 : inventario.getCantidadActual();
        inventario.setCantidadActual(cantidadActual + cantidad);
        inventario.setFechaActualizacion(LocalDate.now());
        almacenProductoRepository.save(inventario);
    }

    private String truncate(String value, int maxLength) {
        if (value == null || value.length() <= maxLength) {
            return value;
        }
        return value.substring(0, maxLength);
    }

    private record CategoriaSeed(String nombre, String descripcion) {
    }

    private record SucursalSeed(String nombre, String direccion, String telefono, String ciudad) {
    }

    private String permissionKey(Permiso permiso) {
        return permissionKey(permiso.getSubject(), permiso.getAction());
    }

    private String permissionKey(String subject, String action) {
        return subject + ":" + action;
    }
}
