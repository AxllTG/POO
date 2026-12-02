package subte.datos.dao.txt;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import subte.datos.dao.EstacionDAO;
import subte.datos.dto.EstacionDTO;

public class EstacionDaoTxt implements EstacionDAO {

    private String rutaArchivo;

    public EstacionDaoTxt(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<EstacionDTO> obtenerTodas() throws Exception {
        List<EstacionDTO> lista = new ArrayList<>();

        InputStream is = null;
        File file = new File(rutaArchivo);
        if (file.exists()) {
            is = new java.io.FileInputStream(file);
        } else {
            is = getClass().getClassLoader().getResourceAsStream(rutaArchivo);
        }

        if (is == null) {
            throw new java.io.FileNotFoundException("No se encontró el archivo de estaciones: " + rutaArchivo);
        }

        try (Scanner scanner = new Scanner(is, StandardCharsets.UTF_8.name())) {
            while (scanner.hasNextLine()) {
                String lineaTexto = scanner.nextLine().trim();
                if (lineaTexto.isEmpty()) continue;
                String[] campos = lineaTexto.split(";");
                if (campos.length >= 3) {
                    lista.add(new EstacionDTO(
                        campos[0].trim(),
                        campos[1].trim(),
                        campos[2].trim()
                    ));
                }
            }
        }
        return lista;
    }
}
