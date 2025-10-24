package system_api.service.venda;

import org.springframework.stereotype.Service;

@Service
@Deprecated // TODO: Implementar futuramente
public class FiscalService {

    public String simularEmissaoNFCe(Long vendaId) {
        // Lógica de integração com API Sefaz (simulada)
        return "XML simulado para Venda ID: " + vendaId;
    }

    public String[] listarXMLs() {
        return new String[]{"xml_venda_1.xml", "xml_venda_2.xml"};
    }
}
