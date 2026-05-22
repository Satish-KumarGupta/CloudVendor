package controller;

import model.Vendor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import response.ResponseHandler;
import service.VendorService;

import java.util.List;

@RestController
@RequestMapping("vendor")
public class VendorController {

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @GetMapping("{vendorId}")
    public ResponseEntity<Object> getVendorDetails(@PathVariable String vendorId){
      return ResponseHandler.responseBuilder(
              "Requested vendor details given",
              HttpStatus.OK,
              vendorService.getVendorDetails(vendorId)
      );
//        return vendorService.getVendorDetails(vendorId);
    }

    @GetMapping
    public List<Vendor> getAllVendors(){
        return vendorService.getAllVendor();
    }

    @PostMapping
    public String createVendor(@RequestBody Vendor vendor){
        return vendorService.createVendor(vendor);
    }

    @PutMapping
    public String updateVendor(@RequestBody Vendor vendor){
        return vendorService.updateVendor(vendor);
    }

    @DeleteMapping("{vendorId}")
    public String deleteVendor(@PathVariable String vendorId){
        return vendorService.deleteVendor(vendorId);
    }

}
