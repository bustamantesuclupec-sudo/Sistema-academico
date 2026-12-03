package pe.edu.academico;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class EstudianteControllerTest {
    @Autowired MockMvc mvc;

    @Test
    void creaYListaEstudiante() throws Exception {
        String json = "{\"codigo\":\"U2026001\",\"nombres\":\"Ana\",\"apellidos\":\"Perez\","
            + "\"correo\":\"ana@uni.edu.pe\",\"carrera\":\"Ingenieria de Sistemas\",\"semestre\":5}";
        mvc.perform(post("/api/estudiantes").contentType(MediaType.APPLICATION_JSON).content(json))
           .andExpect(status().isCreated());
        mvc.perform(get("/api/estudiantes?q=ana")).andExpect(status().isOk())
           .andExpect(jsonPath("$[0].codigo").value("U2026001"));
    }

    @Test
    void rechazaDatosInvalidos() throws Exception {
        mvc.perform(post("/api/estudiantes").contentType(MediaType.APPLICATION_JSON).content("{\"codigo\":\"\"}"))
           .andExpect(status().isBadRequest());
    }
}
