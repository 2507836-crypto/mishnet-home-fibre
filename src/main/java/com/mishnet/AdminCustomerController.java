
package com.mishnet;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/customers")
public class AdminCustomerController {

    private final CustomerRepository customerRepository;

    public AdminCustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Open customer editing page
    @GetMapping("/{id}/edit")
    public String editCustomer(@PathVariable Long id, Model model) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid customer ID: " + id));

        model.addAttribute("customer", customer);

        return "edit-customer";
    }

    // Save edited customer
    @PostMapping("/{id}/update")
    public String updateCustomer(
            @PathVariable Long id,
            @RequestParam String fullName,
            @RequestParam String phone,
            @RequestParam(required = false) String email,
            @RequestParam String location,
            @RequestParam String internetPackage,
            @RequestParam(required = false) String additionalDetails,
            RedirectAttributes redirectAttributes) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid customer ID: " + id));

        customer.setFullName(fullName);
        customer.setPhone(phone);
        customer.setEmail(email);
        customer.setLocation(location);
        customer.setInternetPackage(internetPackage);
        customer.setAdditionalDetails(additionalDetails);

        customerRepository.save(customer);

        redirectAttributes.addFlashAttribute(
                "message", "Customer updated successfully!");

        return "redirect:/admin/dashboard";
    }

    // Delete customer
    @PostMapping("/{id}/delete")
    public String deleteCustomer(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        if (!customerRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute(
                    "message", "Customer not found!");
            return "redirect:/admin/dashboard";
        }

        customerRepository.deleteById(id);

        redirectAttributes.addFlashAttribute(
                "message", "Customer deleted successfully!");

        return "redirect:/admin/dashboard";
    }
}
