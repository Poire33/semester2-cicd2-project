package ie.atu.semester2_project;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NewLineCategory {
    private List<linecategory> myList = new ArrayList<>();

    public List<linecategory> addnewlineCategory(linecategory linecategory)
    {
        myList.add(linecategory);
        return myList;
    }
}
