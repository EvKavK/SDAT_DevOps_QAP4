package Controller;

import Entity.Member;
import Entity.Tournament;
import Repository.MemberRepository;
import Repository.TournamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/tournaments")
@CrossOrigin(origins = "*")
public class TournamentController {

    @Autowired
    private TournamentRepository tournamentRepository;

    @Autowired
    private MemberRepository memberRepository;

    @GetMapping
    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Tournament> getTournamentById(@PathVariable Long id) {
        return tournamentRepository.findById(id);
    }

    @PostMapping
    public Tournament addTournament(@RequestBody Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    @PostMapping("/{tournamentId}/members/{memberId}")
    public Optional<Tournament> addMemberToTournament(@PathVariable Long tournamentId, @PathVariable Long memberId) {
        Optional<Tournament> tournamentOpt = tournamentRepository.findById(tournamentId);
        Optional<Member> memberOpt = memberRepository.findById(memberId);
        if (tournamentOpt.isPresent() && memberOpt.isPresent()) {
            Tournament t = tournamentOpt.get();
            t.getParticipatingMembers().add(memberOpt.get());
            return Optional.of(tournamentRepository.save(t));
        }
        return Optional.empty();
    }

    @DeleteMapping("/{tournamentId}/members/{memberId}")
    public Optional<Tournament> removeMemberFromTournament(@PathVariable Long tournamentId, @PathVariable Long memberId) {
        Optional<Tournament> tournamentOpt = tournamentRepository.findById(tournamentId);
        Optional<Member> memberOpt = memberRepository.findById(memberId);
        if (tournamentOpt.isPresent() && memberOpt.isPresent()) {
            Tournament t = tournamentOpt.get();
            t.getParticipatingMembers().remove(memberOpt.get());
            return Optional.of(tournamentRepository.save(t));
        }
        return Optional.empty();
    }

    @GetMapping("/{id}/members")
    public Optional<Set<Member>> getTournamentMembers(@PathVariable Long id) {
        return tournamentRepository.findById(id).map(Tournament::getParticipatingMembers);
    }

    @GetMapping("/search/start-date")
    public List<Tournament> searchByStartDate(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate) {
        return tournamentRepository.findByStartDate(startDate);
    }

    @GetMapping("/search/location")
    public List<Tournament> searchByLocation(@RequestParam String location) {
        return tournamentRepository.findByLocationContainingIgnoreCase(location);
    }
}