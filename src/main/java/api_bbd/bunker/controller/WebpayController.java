package api_bbd.bunker.controller;

import cl.transbank.common.IntegrationApiKeys;
import cl.transbank.common.IntegrationCommerceCodes;
import cl.transbank.webpay.webpayplus.WebpayPlus;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCommitResponse;
import cl.transbank.webpay.webpayplus.responses.WebpayPlusTransactionCreateResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/webpay")
@CrossOrigin(origins = "*")
public class WebpayController {

    private static final String BACKEND_RETURN_URL = "http://localhost:8080/api/webpay/confirmar";
    private static final String FRONTEND_URL = "http://localhost:5173";

    private WebpayPlus.Transaction buildTransaction() {
        return WebpayPlus.Transaction.buildForIntegration(
                IntegrationCommerceCodes.WEBPAY_PLUS,
                IntegrationApiKeys.WEBPAY
        );
    }

    // 1. Inicia la transacción desde el carrito/checkout
    @PostMapping("/crear")
    public ResponseEntity<?> crearTransaccion(@RequestBody Map<String, Object> body) {
        try {
            double amount = Double.parseDouble(body.get("amount").toString());
            String buyOrder = "RV-" + System.currentTimeMillis();
            String sessionId = UUID.randomUUID().toString();

            WebpayPlusTransactionCreateResponse response =
                    buildTransaction().create(buyOrder, sessionId, amount, BACKEND_RETURN_URL);

            return ResponseEntity.ok(Map.of(
                    "url", response.getUrl(),
                    "token", response.getToken(),
                    "buyOrder", buyOrder
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "No se pudo iniciar la transacción en Webpay: " + e.getMessage()
            ));
        }
    }

    // 2. Transbank redirige aquí al terminar (vía GET o POST)
    @RequestMapping(value = "/confirmar", method = {RequestMethod.GET, RequestMethod.POST})
    public void confirmarTransaccion(
            @RequestParam(value = "token_ws", required = false) String tokenWs,
            @RequestParam(value = "TBK_TOKEN", required = false) String tbkToken,
            HttpServletResponse response
    ) throws IOException {

        // Si el usuario anuló la compra en el formulario de Webpay
        if (tokenWs == null || tbkToken != null) {
            response.sendRedirect(FRONTEND_URL + "/pago-error");
            return;
        }

        try {
            WebpayPlusTransactionCommitResponse commitResponse =
                    buildTransaction().commit(tokenWs);

            // Código 0 y estado AUTHORIZED confirman pago exitoso
            if (commitResponse.getResponseCode() == 0
                    && "AUTHORIZED".equals(commitResponse.getStatus())) {
                response.sendRedirect(
                        FRONTEND_URL + "/compra-exitosa?orden=" + commitResponse.getBuyOrder()
                                + "&monto=" + commitResponse.getAmount()
                );
            } else {
                response.sendRedirect(FRONTEND_URL + "/pago-error");
            }
        } catch (Exception e) {
            response.sendRedirect(FRONTEND_URL + "/pago-error");
        }
    }
}