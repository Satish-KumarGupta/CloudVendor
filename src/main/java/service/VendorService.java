package service;

import model.Vendor;

import java.util.List;

public interface VendorService {

    public String createVendor(Vendor vendor);
    public String updateVendor(Vendor vendor);
    public String deleteVendor(String VendorId);
    public Vendor getVendorDetails(String vendorId);
    public List<Vendor> getAllVendor();

}
