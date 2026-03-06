package ie.atu.semester2_project;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NewStation {
    private List<station> myList = new ArrayList<>();

    public List<station> addStation(station station)
    {
        myList.add(station);
        return myList;
    }
}
