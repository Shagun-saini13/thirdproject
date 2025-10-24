package com.Shagun.thirdproject.controller;
import com.Shagun.thirdproject.model.Location;
import com.Shagun.thirdproject.service.LocationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/location")
public class LocationController {
    private final LocationService mmm;
    public LocationController(LocationService kkk){
        this.mmm = kkk;
    }
//    get all Locations
    @GetMapping
//    public Location getLocation(){
//
//        return mmm.getLocation();
//    }
//}
    public List<Location> getAllLocation(){
        return mmm.getAllLocation();
    }
    @GetMapping("/{id}")
    public Location getLocationById(@PathVariable long id){
        return mmm.getLocationById(id);
    }

    @PostMapping
    public Location addLocaton(@RequestBody Location locatiion){
        return mmm.addLocation(locatiion);
    }

    @DeleteMapping("/{id}")
    public String deleteLocation(@PathVariable long id){
        return mmm.deleteLocation(id) ? "Location deleted successfully" : "Location not found";
    }

    @PutMapping("/{id}")
    public Location updateLocation(@PathVariable long id, @RequestBody Location updatedLocation){
        return mmm.updateLocation(id, updatedLocation);
    }
}