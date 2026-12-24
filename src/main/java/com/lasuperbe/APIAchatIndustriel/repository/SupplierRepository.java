package com.lasuperbe.APIAchatIndustriel.repository;

import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Integer> {

    @Query(
            value = "SELECT id, name, siret, country, city, email, created_at FROM suppliers s ORDER BY s.id",
            nativeQuery = true
    )
    public List<Supplier> fetchAllSuppliers();

    @Query(
            value = "SELECT id, name, siret, country, city, email, created_at FROM suppliers s where s.id= :id",
            nativeQuery = true
    )
    public Supplier fetchASupplier(Integer id);

    @Modifying
    @Transactional
    @Query(
            value = """
            INSERT INTO suppliers (name, siret, country, city, email)
            VALUES (:name, :siret, :country, :city, :email)
            """,
            nativeQuery = true
    )
    public Integer createASupplier(
            @Param("name") String name, @Param("siret") String siret, @Param("country") String country,
            @Param("city") String city, @Param("email") String email);

    @Modifying
    @Transactional
    @Query(
            value = """
                    UPDATE suppliers
                    SET name = :name, siret= :siret, country = :country, city = :city, email = :email
                    WHERE id = :id
                    """,
            nativeQuery = true
    )
    public Integer updateASupplier(
            @Param("name") String name, @Param("siret") String siret, @Param("country") String country,
            @Param("city") String city, @Param("email") String email, Integer id);

    @Transactional
    @Modifying
    @Query(value = "UPDATE suppliers SET name = :name WHERE id = :id", nativeQuery = true)
    int updateSupplierName(@Param("id") Integer id, @Param("name") String name);

    @Transactional
    @Modifying
    @Query(value = "UPDATE suppliers SET city = :city WHERE id = :id", nativeQuery = true)
    int updateSupplierCity(@Param("id") Integer id, @Param("city") String city);

    @Transactional
    @Modifying
    @Query(
            value = "DELETE FROM suppliers WHERE id= :id",
            nativeQuery = true
    )
    public Integer deleteASupplier(Integer id);

    @Query(
            value = "SELECT id, name, siret, country, city, email, created_at FROM suppliers s WHERE name= :name and siret= :siret",
            nativeQuery = true
    )
    public Optional<Supplier> fetchLastSupplierInserted(@Param("name") String name, @Param("siret") String siret);

    @Query(
            value = "SELECT id, name, siret, country, city, email, created_at FROM suppliers s WHERE s.id = :id",
            nativeQuery = true
    )
    public Optional<Supplier> fetchSupplierById(@Param("id") Integer id);
}
