package ie.atu.semester2_project;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NewLine {
    private List<line> myList = new ArrayList<>();

    public List<line> addnewLine(line line)
    {
        myList.add(line);
        return myList;
    }
}
