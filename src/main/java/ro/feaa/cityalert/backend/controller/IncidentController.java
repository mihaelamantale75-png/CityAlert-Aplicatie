package ro.feaa.cityalert.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ro.feaa.cityalert.backend.model.*;
import ro.feaa.cityalert.backend.repository.*;

@RestController
@RequestMapping("/api/incidente")
public class IncidentController {

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private UtilizatorAnonimRepository utilizatorRepository;

    // Definim ce date asteptam sa primim de la aplicatia mobila
    public static class RaportRequest {
        public Integer categorieId;
        public String dispozitivToken; // ID-ul unic, dar anonim, al telefonului
        public String descriere;
        public Double latitudine;
        public Double longitudine;
    }

    @PostMapping("/raporteaza")
    public String raporteazaIncident(@RequestBody RaportRequest request) {

        // 1. Găsim utilizatorul anonim sau îl creăm dacă e prima dată când raportează
        UtilizatorAnonim user = utilizatorRepository.findByDispozitivToken(request.dispozitivToken)
                .orElseGet(() -> {
                    UtilizatorAnonim newUser = new UtilizatorAnonim();
                    newUser.setDispozitivToken(request.dispozitivToken);
                    return utilizatorRepository.save(newUser);
                });

        // 2. Găsim categoria din baza de date
        Categoria cat = categoriaRepository.findById(request.categorieId).orElse(null);

        // 3. Construim și salvăm incidentul
        Incident incident = new Incident();
        incident.setCategoria(cat);
        incident.setUtilizator(user);
        incident.setDescriere(request.descriere);
        incident.setLatitudine(request.latitudine);
        incident.setLongitudine(request.longitudine);

        incidentRepository.save(incident);

        return "Incident raportat cu succes în baza de date!";
    }
}
