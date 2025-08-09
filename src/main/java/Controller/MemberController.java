package Controller;

import Entity.Member;
import Repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "*")
public class MemberController {

    @Autowired
    private MemberRepository memberRepository;

    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Member> getMemberById(@PathVariable Long id) {
        return memberRepository.findById(id);
    }

    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    @GetMapping("/search/name")
    public List<Member> searchByName(@RequestParam String name) {
        return memberRepository.findByNameContainingIgnoreCase(name);
    }

    @GetMapping("/search/membership-type")
    public List<Member> searchByMembershipType(@RequestParam String membershipType) {
        return memberRepository.findByMembershipType(membershipType);
    }

    @GetMapping("/search/phone")
    public List<Member> searchByPhone(@RequestParam String phoneNumber) {
        return memberRepository.findByPhoneNumberContaining(phoneNumber);
    }

    @GetMapping("/search/email")
    public List<Member> searchByEmail(@RequestParam String email) {
        return memberRepository.findByEmailContaining(email);
    }

    @GetMapping("/search/tournament-date")
    public List<Member> searchByTournamentStartDate(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate) {
        return memberRepository.findMembersByTournamentStartDate(startDate);
    }
}