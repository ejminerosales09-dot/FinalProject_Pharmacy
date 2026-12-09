
package medistockModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.math.BigDecimal;

public class PosCart {
    
     private final List<CartItem> items = new ArrayList<>();
     
     public CartItem addMedicine(Medicine medicine){
         Objects.requireNonNull(medicine, "medicine");
         
         CartItem existing = findByMedicineId(medicine.getMedicineId());
         if(existing !=null){
             existing.setQuantity(existing.getQuantity() + 1);
             return existing;
             
         }
      CartItem line = new CartItem(medicine, CartItem.MIN_QUANTITY);
        items.add(line);
        return line;
    }


    public int setQuantity(CartItem item, int quantity) {
        if (item == null || !items.contains(item)) {
            return 0;
        }
        return item.setQuantity(quantity);
    }

   
    public boolean removeItem(CartItem item) {
        return items.remove(item);
    }


    public void clear() {
        items.clear();
    }

    //Reading the cart

    //snapshot of the lines in the order they were first added
    public List<CartItem> getItems() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }

    public CartItem findByMedicineId(String medicineId) {
        if (medicineId == null) {
            return null;
        }
        for (CartItem line : items) {
            if (line.getMedicine().getMedicineId().equalsIgnoreCase(medicineId.trim())) {
                return line;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

   
    public int getLineCount() {
        return items.size();
    }

   
    public int getTotalItemCount() {
        int total = 0;
        for (CartItem line : items) {
            total += line.getQuantity();
        }
        return total;
    }

 
    public BigDecimal getSubtotal() {
        BigDecimal subtotal = new BigDecimal("0.00");
        for (CartItem line : items) {
            subtotal = subtotal.add(line.getLineTotal());
        }
        return subtotal;
    }

    //Amount the customer owes
   
    public BigDecimal getTotalDue() {
        return getSubtotal();
    }

    // Prescription checks

    public boolean hasPrescriptionItems() {
        return getPrescriptionItemCount() > 0;
    }


    public int getPrescriptionItemCount() {
        int count = 0;
        for (CartItem line : items) {
            if (line.isPrescriptionRequired()) {
                count++;
            }
        }
        return count;
    }

    public List<CartItem> getUnverifiedPrescriptionItems() {
        List<CartItem> pending = new ArrayList<>();
        for (CartItem line : items) {
            if (!line.isPrescriptionCleared()) {
                pending.add(line);
            }
        }
        return pending;
    }

    public boolean isReadyForCheckout() {
        return !items.isEmpty() && getUnverifiedPrescriptionItems().isEmpty();
         
     }
}
