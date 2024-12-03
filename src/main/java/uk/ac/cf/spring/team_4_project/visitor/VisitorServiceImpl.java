package uk.ac.cf.spring.team_4_project.visitor;

import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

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
    public List getSites() {
        return visitorRepository.getSites();
    }
    // code for if client wants visitors to be able to pick staff members
//    @Override
//    public List getStaff(Long id) {
//        return visitorRepository.getStaff(id);
//    }
    @Override
    public List getToken(VisitorDetails visitor){return visitorRepository.getToken(visitor);}
}
