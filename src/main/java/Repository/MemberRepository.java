package Repository;

import Entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByNameContainingIgnoreCase(String name);
    List<Member> findByMembershipType(String membershipType);
    List<Member> findByPhoneNumberContaining(String phoneNumber);
    List<Member> findByEmailContaining(String email);

    @Query("SELECT DISTINCT m FROM Tournament t JOIN t.participatingMembers m WHERE t.startDate = :startDate")
    List<Member> findMembersByTournamentStartDate(@Param("startDate") Date startDate);
}