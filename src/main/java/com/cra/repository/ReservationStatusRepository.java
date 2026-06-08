package com.cra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cra.entity.ReservationStatusCommEntity;


@Repository
public interface ReservationStatusRepository extends JpaRepository<ReservationStatusCommEntity,Long> {

	public static final String FETCH_BOOK_COMM_STATUS = " select b from "
			+ " ReservationStatusCommEntity b where "
			+ " b.eventType = 'COMM_AWAIT' ";
	
	@Query(FETCH_BOOK_COMM_STATUS)
	List<ReservationStatusCommEntity> getReservationCommStatus();
	
}
