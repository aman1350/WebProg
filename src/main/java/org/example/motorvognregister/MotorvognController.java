package org.example.motorvognregister;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MotorvognController {

    @Autowired
    private MotorvognRepository rep;

    @PostMapping("/lagre")
    public void lagreBil(@RequestBody Motorvogn motorvogn){
        rep.lagreMotorvogn(motorvogn);
    }

    @GetMapping("/hentAlle")
    public List<Motorvogn> hentAlle(){return rep.hentAlleVogner();}

    @GetMapping("/slettEnVogn")
    public void slettEnVogn(String tlfNr){rep.slettEnMotorvogn(tlfNr);}

    @GetMapping("/slettAlle")
    public void slettAlle(){rep.slettAlleMotorvogner();}
}
