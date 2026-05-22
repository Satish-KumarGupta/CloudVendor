package service.implement;

import exception.VendorNotFoundException;
import model.Vendor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.VendorRepository;
import service.VendorService;

import java.util.List;

@Service
public class VendorServiceImplement implements VendorService {

    @Autowired
    VendorRepository vendorrepository;

    public VendorServiceImplement(VendorRepository vendorrepository) {
        this.vendorrepository = vendorrepository;
    }

    @Override
    public String createVendor(Vendor vendor) {
        vendorrepository.save(vendor);
        return "saved successfully";
    }

    @Override
    public String updateVendor(Vendor vendor) {
        vendorrepository.save(vendor);
        return "updated successfully";
    }

    @Override
    public String deleteVendor(String VendorId) {
        vendorrepository.deleteById(VendorId);
        return "deleted successfully";
    }

    @Override
    public Vendor getVendorDetails(String vendorId) {
        if(vendorrepository.findById(vendorId).isEmpty()){
            throw  new VendorNotFoundException("Requested vendor dose not exist");
        }
        return vendorrepository.findById(vendorId).get();
    }

    @Override
    public List<Vendor> getAllVendor() {
        return vendorrepository.findAll();
    }
}
