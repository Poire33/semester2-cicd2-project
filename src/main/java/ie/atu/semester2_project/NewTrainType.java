package ie.atu.semester2_project;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NewTrainType {
    private List<traintype> myList = new ArrayList<>();

    public List<traintype> addnewtrainType(traintype traintype)
    {
        myList.add(traintype);
        return myList;
    }
}
