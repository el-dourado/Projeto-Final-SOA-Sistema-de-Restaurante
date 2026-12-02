package br.com.restaurante.servidor;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class QrCodeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String mesaParam = req.getParameter("mesa");
        String baseCardapio = System.getenv().getOrDefault(
                "RESTAURANTE_CARDAPIO_URL",
                req.getScheme() + "://" + req.getServerName() + ":" + req.getServerPort()
                        + req.getContextPath() + "/api/cardapio");

        String conteudo = (mesaParam != null && !mesaParam.isBlank())
                ? baseCardapio + "?mesa=" + mesaParam.trim()
                : baseCardapio;

        try {
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(conteudo, BarcodeFormat.QR_CODE, 300, 300);
            res.setContentType("image/png");
            res.setHeader("Cache-Control", "no-store");
            MatrixToImageWriter.writeToStream(matrix, "PNG", res.getOutputStream());
        } catch (WriterException e) {
            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Falha ao gerar QR Code.");
        }
    }
}
