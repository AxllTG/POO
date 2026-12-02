package subte.datos.dao.txt;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import subte.datos.dao.TramoDAO;
import subte.datos.dto.TramoDTO;

public class TramoDaoTxt implements TramoDAO {

    private String rutaArchivo;

    public TramoDaoTxt(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<TramoDTO> obtenerTodos() throws Exception {
        List<TramoDTO> lista = new ArrayList<>();

        InputStream is = null;
        File file = new File(rutaArchivo);
        if (file.exists()) {
            is = new java.io.FileInputStream(file);
        } else {
            is = getClass().getClassLoader().getResourceAsStream(rutaArchivo);
        }

        if (is == null) {
            throw new java.io.FileNotFoundException("No se encontró el archivo de tramos: " + rutaArchivo);
        }

        try (Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name())) {
            while (scanner.hasNextLine()) {
                String lineaTexto = scanner.nextLine().trim();
                if (lineaTexto.isEmpty()) continue;
                String[] campos = lineaTexto.split(";");
                if (campos.length >= 4) {
                    lista.add(new TramoDTO(
                        campos[0].trim(),
                        campos[1].trim(),
                        Integer.parseInt(campos[2].trim()),
                        Integer.parseInt(campos[3].trim())
                    ));
                }
            }
        }
        return lista;
    }
}
