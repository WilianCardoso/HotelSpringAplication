package com.hotelspringapp.repository;

import com.hotelspringapp.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    
    @Query("SELECT r FROM Reserva r WHERE r.hospede.idHospede = :idHospede")
    List<Reserva> findByHospedeId(@Param("idHospede") Long idHospede);
    
    @Query("SELECT r FROM Reserva r WHERE r.hotel.idHotel = :idHotel")
    List<Reserva> findByHotelId(@Param("idHotel") Long idHotel);
    
    @Query("SELECT r FROM Reserva r WHERE r.hospede.idHospede = :idHospede AND r.hotel.idHotel = :idHotel")
    List<Reserva> findByHospedeAndHotelId(@Param("idHospede") Long idHospede, @Param("idHotel") Long idHotel);

            @Query("SELECT COUNT(r) FROM Reserva r WHERE " +
           "r.hotel.idHotel = :idHotel AND " +
           "r.status IN ('CONFIRMADA', 'CHECKIN_REALIZADO') AND " +
           "((r.dataCheckIn BETWEEN :checkIn AND :checkOut) OR " +
           "(r.dataCheckOut BETWEEN :checkIn AND :checkOut) OR " +
           "(r.dataCheckIn <= :checkIn AND r.dataCheckOut >= :checkOut))")
    int countReservasAtivasNoPeriodo(@Param("idHotel") Long idHotel,
                                   @Param("checkIn") LocalDateTime checkIn,
                                   @Param("checkOut") LocalDateTime checkOut);
    
    @Query("SELECT COUNT(r) FROM Reserva r WHERE " +
           "r.hotel.idHotel = :idHotel AND " +
           "r.andar = :andar AND " +
           "r.status IN ('CONFIRMADA', 'CHECKIN_REALIZADO') AND " +
           "((r.dataCheckIn BETWEEN :checkIn AND :checkOut) OR " +
           "(r.dataCheckOut BETWEEN :checkIn AND :checkOut) OR " +
           "(r.dataCheckIn <= :checkIn AND r.dataCheckOut >= :checkOut))")
    int countQuartosOcupadosNoAndar(@Param("idHotel") Long idHotel,
                                  @Param("andar") int andar,
                                  @Param("checkIn") LocalDateTime checkIn,
                                  @Param("checkOut") LocalDateTime checkOut);
}