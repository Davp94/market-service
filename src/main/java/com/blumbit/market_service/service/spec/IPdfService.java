package com.blumbit.market_service.service.spec;

import java.util.Map;

public interface IPdfService {

    byte[] generatePdfReport(String templateName, Map<String, Object> data);
}
