package com.Shagun.thirdproject.service;
import com.Shagun.thirdproject.model.Location;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class LocationService {
//    public Location getLocation() {
//        return new Location(1, "John doe", "Delhi");
//    }
//    Hardcoded list of Locations
    private final List<Location> locations = new ArrayList<>();
//    Constructor to initialize sample data
    public LocationService(){
        locations.add(new Location(1, "Central Park", "New York"));
        locations.add(new Location(2, "Eiffel Tower", "Paris"));
        locations.add(new Location(3, "Taj Mahal", "Agra"));
    }
//    get all Locations
    public List<Location>getAllLocation(){
        return locations;
    }
//    Get single Location by ID using traditional for loop
    public Location getLocationById(long id){
        for(int i=0; i<locations.size(); i++){
            Location l= locations.get(i);  //get Location at ndex i
            if(l.getId()==id){  //check if ID matches
                return l;  //return Location if found
            }
        }
        return null;  //return null if not found
    }

//    LAB 7 START HERE
    public Location addLocation(Location location){
        locations.add(location);
        return location;
    }

    public boolean deleteLocation(long id){
        for(int i=0; i < locations.size() ; i++){
            if(locations.get(i).getId() == id){
                locations.remove(i);
                return true;
            }
        }
        return false;
    }

   public Location updateLocation(long id, Location updatedLocation){
        for(int i=0 ; i<locations.size() ; i++){
            Location l = locations.get(i);
            if(l.getId() == id){
                l.setName(updatedLocation.getName());
                l.setCity(updatedLocation.getCity());
                return l;
            }
        }
        return null;
    }
}
