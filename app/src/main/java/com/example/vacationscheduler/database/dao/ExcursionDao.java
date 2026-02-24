package com.example.vacationscheduler.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.vacationscheduler.entities.Excursion;
import java.util.List;

@Dao
public interface ExcursionDao {
    @Query("SELECT * FROM excursions WHERE vacationId = :vacationId ORDER BY date")
    List<Excursion> getExcursionsForVacation(int vacationId);

    @Query("SELECT * FROM excursions WHERE excursionId = :id")
    Excursion getExcursionById(int id);

    @Insert
    void insertExcursion(Excursion excursion);

    @Update
    void updateExcursion(Excursion excursion);

    @Delete
    void deleteExcursion(Excursion excursion);
}