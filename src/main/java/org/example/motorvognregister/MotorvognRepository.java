package org.example.motorvognregister;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MotorvognRepository {
    @Autowired
    private JdbcTemplate db;

    public void lagreMotorvogn(Motorvogn motorvogn){
        String sql = "INSERT INTO Motorvogner(bilMerke, aarsModell, eier, email, tlfNr) VALUES(?,?,?,?,?)";
        db.update(sql, motorvogn.getBilMerke(),motorvogn.getAarsModell(),motorvogn.getEier(),
                motorvogn.getEmail(),motorvogn.getTlfNr());

    }
    public List<Motorvogn> hentAlleVogner(){
        String sql = "SELECT * FROM Motorvogner ORDER BY eier";
        return db.query(sql, new BeanPropertyRowMapper(Motorvogn.class));
    }
    public void slettEnMotorvogn(String tlfNr){
        String sql = "DELETE FROM Motorvogner WHERE tlfNr = ?";
        db.update(sql, tlfNr);
    }

    public void slettAlleMotorvogner(){
        String sql = "DELETE FROM Motorvogner";
        db.update(sql);
    }
}
