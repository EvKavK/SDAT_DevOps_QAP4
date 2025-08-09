package Entity;

import javax.persistence.*;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tournaments")
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date startDate;

    @Column(name = "end_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date endDate;

    @Column(nullable = false)
    private String location;

    @Column(name = "entry_fee", nullable = false)
    private double entryFee;

    @Column(name = "cash_prize_amount", nullable = false)
    private double cashPrizeAmount;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "tournament_members",
        joinColumns = @JoinColumn(name = "tournament_id"),
        inverseJoinColumns = @JoinColumn(name = "member_id")
    )
    private Set<Member> participatingMembers = new HashSet<>();

    public Tournament() {}

    public Tournament(Date startDate, Date endDate, String location, double entryFee, double cashPrizeAmount) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.entryFee = entryFee;
        this.cashPrizeAmount = cashPrizeAmount;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getEntryFee() { return entryFee; }
    public void setEntryFee(double entryFee) { this.entryFee = entryFee; }

    public double getCashPrizeAmount() { return cashPrizeAmount; }
    public void setCashPrizeAmount(double cashPrizeAmount) { this.cashPrizeAmount = cashPrizeAmount; }

    public Set<Member> getParticipatingMembers() { return participatingMembers; }
    public void setParticipatingMembers(Set<Member> participatingMembers) { this.participatingMembers = participatingMembers; }
}