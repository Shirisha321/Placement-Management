package com.example.placement.Repository;

	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.stereotype.Repository;

	import com.example.placement.Entity.Placement;

	@Repository
	public interface PlacementRepo extends JpaRepository<Placement,Long> {
	}


