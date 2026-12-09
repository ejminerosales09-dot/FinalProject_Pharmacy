package medistockModel;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PosCart {
    private final List<CartItem> items = new ArrayList<>();

    public CartItem addMedicine(Medicine medicine) {
        Objects.requireNonNull(medicine, "medicine");
        CartItem existing = findByMedicineId(medicine.getMedicineId());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + 1);
            return existing;
        }
        CartItem item = new CartItem(medicine);
        items.add(item);
        return item;
    }

    public int setQuantity(CartItem item, int quantity) {
        return item != null && items.contains(item) ? item.setQuantity(quantity) : 0;
    }

    public boolean removeItem(CartItem item) { return items.remove(item); }
    public void clear() { items.clear(); }
    public List<CartItem> getItems() { return List.copyOf(items); }

    public CartItem findByMedicineId(String medicineId) {
        if (medicineId == null) return null;
        String target = medicineId.trim();
        for (CartItem item : items) {
            if (item.getMedicine().getMedicineId().equalsIgnoreCase(target)) return item;
        }
        return null;
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public int getLineCount() { return items.size(); }

    public int getTotalItemCount() {
        int total = 0;
        for (CartItem item : items) total += item.getQuantity();
        return total;
    }

    public BigDecimal getSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (CartItem item : items) subtotal = subtotal.add(item.getLineTotal());
        return subtotal;
    }

    public BigDecimal getTotalDue() { return getSubtotal(); }
}
