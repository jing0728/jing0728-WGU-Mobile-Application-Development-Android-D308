package com.example.vacationscheduler.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.vacationscheduler.entities.Vacation;
import java.util.List;

@Dao
public interface VacationDao {
    @Query("SELECT * FROM vacations ORDER BY startDate")
    List<Vacation> getAllVacations();

    @Query("SELECT * FROM vacations WHERE vacationId = :id")
    Vacation getVacationById(int id);

    @Insert
    void insertVacation(Vacation vacation);

    @Update
    void updateVacation(Vacation vacation);

    @Delete
    void deleteVacation(Vacation vacation);

    @Query("SELECT COUNT(*) FROM excursions WHERE vacationId = :vacationId")
    int getExcursionCountForVacation(int vacationId);
}