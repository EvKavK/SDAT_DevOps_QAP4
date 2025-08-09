package org.example;

import Entity.Member;
import Entity.Tournament;
import Repository.MemberRepository;
import Repository.TournamentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private TournamentRepository tournamentRepository;

    @Override
    public void run(String... args) {
        if (memberRepository.count() == 0) {
            initializeSampleData();
        }
    }

    private void initializeSampleData() {
        Member member1 = new Member(
            "John O'Brien",
            "123 Signal Hill Road, St. John's, NL A1A 1A1",
            "john.obrien@email.ca",
            "709-555-1234",
            new Date(),
            12,
            "PREMIUM"
        );

        Member member2 = new Member(
            "Sarah MacDonald",
            "456 Water Street, St. John's, NL A1B 2C3",
            "sarah.macdonald@email.ca",
            "709-555-9876",
            new Date(),
            6,
            "BASIC"
        );

        Member member3 = new Member(
            "Mike Walsh",
            "789 Duckworth Street, St. John's, NL A1C 4D5",
            "mike.walsh@email.ca",
            "709-555-4567",
            new Date(),
            24,
            "VIP"
        );

        Member member4 = new Member(
            "Lisa Connors",
            "321 George Street, St. John's, NL A1D 6E7",
            "lisa.connors@email.ca",
            "709-555-7890",
            new Date(),
            18,
            "PREMIUM"
        );

        memberRepository.save(member1);
        memberRepository.save(member2);
        memberRepository.save(member3);
        memberRepository.save(member4);

        Tournament tournament1 = new Tournament(
            new Date(System.currentTimeMillis() + 86400000L * 30),
            new Date(System.currentTimeMillis() + 86400000L * 32),
            "Bally Haly Golf & Curling Club, St. John's",
            150.00,
            5000.00
        );

        Tournament tournament2 = new Tournament(
            new Date(System.currentTimeMillis() + 86400000L * 60),
            new Date(System.currentTimeMillis() + 86400000L * 62),
            "Humber Valley Resort, Corner Brook",
            300.00,
            10000.00
        );

        Tournament tournament3 = new Tournament(
            new Date(System.currentTimeMillis() + 86400000L * 90),
            new Date(System.currentTimeMillis() + 86400000L * 92),
            "Terra Nova Golf Resort, Port Blandford",
            200.00,
            7500.00
        );

        tournament1.getParticipatingMembers().add(member1);
        tournament1.getParticipatingMembers().add(member2);
        tournament1.getParticipatingMembers().add(member4);

        tournament2.getParticipatingMembers().add(member1);
        tournament2.getParticipatingMembers().add(member3);
        tournament2.getParticipatingMembers().add(member4);

        tournament3.getParticipatingMembers().add(member2);
        tournament3.getParticipatingMembers().add(member3);

        tournamentRepository.save(tournament1);
        tournamentRepository.save(tournament2);
        tournamentRepository.save(tournament3);

        System.out.println("Sample data initialized successfully!");
    }
} 