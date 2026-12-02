package subte.datos.dao.txt;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import subte.datos.dao.LineaDAO;
import subte.datos.dto.LineaDTO;

public class LineaDaoTxt implements LineaDAO {

    private String rutaArchivo;

    public LineaDaoTxt(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<LineaDTO> obtenerTodas() throws Exception {
        List<LineaDTO> lista = new ArrayList<>();

        InputStream is = null;
        File file = new File(rutaArchivo);
        if (file.exists()) {
            is = new java.io.FileInputStream(file);
        } else {
            is = getClass().getClassLoader().getResourceAsStream(rutaArchivo);
        }

        if (is == null) {
            throw new java.io.FileNotFoundException("No se encontró el archivo de líneas: " + rutaArchivo);
        }

        try (Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name())) {
            while (scanner.hasNextLine()) {
                String lineaTexto = scanner.nextLine().trim();
                if (lineaTexto.isEmpty()) continue;
                String[] campos = lineaTexto.split(";");
                if (campos.length >= 2) {
                    lista.add(new LineaDTO(campos[0].trim(), campos[1].trim()));
                }
            }
        }
        return lista;
    }
}
