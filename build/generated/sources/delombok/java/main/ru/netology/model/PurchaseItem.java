package ru.netology.model;

public class PurchaseItem {
    private int itemId;
    private int itemPrise;
    private int count;

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getItemPrise() {
        return itemPrise;
    }

    public void setItemPrise(int itemPrise) {
        this.itemPrise = itemPrise;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof PurchaseItem)) return false;
        final PurchaseItem other = (PurchaseItem) o;
        if (!other.canEqual((Object) this)) return false;
        if (this.getItemId() != other.getItemId()) return false;
        if (this.getItemPrise() != other.getItemPrise()) return false;
        if (this.getCount() != other.getCount()) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof PurchaseItem;
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * PRIME + this.getItemId();
        result = result * PRIME + this.getItemPrise();
        result = result * PRIME + this.getCount();
        return result;
    }

    @Override
    public String toString() {
        return "PurchaseItem(itemId=" + this.getItemId() + ", itemPrise=" + this.getItemPrise() + ", count=" + this.getCount() + ")";
    }

    public PurchaseItem() {
    }

    public PurchaseItem(final int itemId, final int itemPrise, final int count) {
        this.itemId = itemId;
        this.itemPrise = itemPrise;
        this.count = count;
    }
}
