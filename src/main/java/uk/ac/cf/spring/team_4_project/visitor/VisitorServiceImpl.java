package uk.ac.cf.spring.team_4_project.visitor;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.team_4_project.hashing.HashDetails;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class VisitorServiceImpl implements VisitorService{
    private VisitorRepository visitorRepository;
    public VisitorServiceImpl(VisitorRepository aVisitorRepository) {
        this.visitorRepository = aVisitorRepository;
    }

    @Override
    public void addInitDetails(VisitorDetails visitor, String name, String email) {
        // this is to check whether the user has a surname or not
        String[] name_arr = name.split(" ");
        if (name_arr.length > 1) {
            String name_1 = "";
            String name_2 = "";
            int iterations = 0;
            for (String word : name_arr) {
                if (iterations == 0) {
                    name_1 = word;
                } else {
                    name_2 = word;
                }
                iterations++;
            }
            visitor.setInitDetails(name_1, name_2, email);
        } else {
            visitor.setInitDetails(name, email);
        }
    }
    @Override
    public void addVisitor(VisitorDetails visitor) {
        visitorRepository.addVisitor(visitor);
    }
    @Override
    public Boolean CheckEmail(String email){
        return visitorRepository.CheckEmailExists(email);
    }
    @Override
    public List getSites() {
        return visitorRepository.getSites();
    }
    // code for if client wants visitors to be able to pick staff members
//    @Override
//    public List getStaff(Long id) {
//        return visitorRepository.getStaff(id);
//    }
    @Override
    public String getHashedToken(HashDetails hashDetails, String firstname, String surname, String email, String organisation, LocalDateTime start_time, LocalDateTime end_time, Long site_id, int authorisation, String role) {
        List<Object> detailsList = new ArrayList<>();
        detailsList.add("visitors//");
        detailsList.add(email);
        detailsList.add("//");
        detailsList.add(firstname);
        detailsList.add(surname);
        detailsList.add(organisation);
        detailsList.add(start_time);
        detailsList.add(end_time);
        detailsList.add(site_id);
        detailsList.add(authorisation);
        detailsList.add(role);
        return hashDetails.hashList(detailsList);
    }
    public List<Integer> getVisitorAuthorisation(String email){return visitorRepository.getVisitorAuthorisation(email);}

    public Map getUserInfo(VisitorDetails visitor){
        return visitorRepository.getUserInfo(visitor);
    }
}
