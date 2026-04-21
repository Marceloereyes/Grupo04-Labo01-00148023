package com.server.app.actividad.repositories;



import com.server.app.actividad.common.listaBows;
import com.server.app.actividad.model.Bow;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class bowRepository {

    private final listaBows listaBows;

    public List<Bow> findAll() {
        return listaBows.getBows();
    }
}