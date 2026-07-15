package com.cyber.posb.core.domain.model;

import androidx.room.Ignore;

public class Sale2 {
    private int id;
    private String tran_no;
    private String table_no;
    private String order_no;
    private String old_order_no;
    private String terminal_no;
    private String cashier;
    private String server;
    private String service;
    private String notes;
    private String prod_code;
    private String prod_desc;
    private String cat_code;
    private String dept_code;
    private String vatable;
    private String trans_vatable;
    private double qty;
    private double unit_price;
    private double selling_price;
    private double promo_price;
    private double total_amount;
    private double total_selling_amount;
    private double total_promo_amount;
    private String isPromo;
    private String isDiscounted;
    private String disc_scope;
    private String disc_type;
    private double disc_qty;
    private double disc_value;
    private double disc_amount;
    private double less_vat;
    private double add_vat;
    private String sale_date;
    private String sale_time;
    private String isCanceled;
    private String isSynced;

    /** Constructors */
    public Sale2() {
    }

    public Sale2(int id, String tran_no, String table_no, String order_no, String old_order_no, String terminal_no, String cashier, String server, String service, String notes, String prod_code, String prod_desc, String cat_code, String dept_code, String vatable, String trans_vatable, double qty, double unit_price, double selling_price, double promo_price, double total_amount, double total_selling_amount, double total_promo_amount, String isPromo, String isDiscounted, String disc_scope, String disc_type, double disc_qty, double disc_value, double disc_amount, double less_vat, double add_vat, String sale_date, String sale_time, String isCanceled, String isSynced) {
        this.id = id;
        this.tran_no = tran_no;
        this.table_no = table_no;
        this.order_no = order_no;
        this.old_order_no = old_order_no;
        this.terminal_no = terminal_no;
        this.cashier = cashier;
        this.server = server;
        this.service = service;
        this.notes = notes;
        this.prod_code = prod_code;
        this.prod_desc = prod_desc;
        this.cat_code = cat_code;
        this.dept_code = dept_code;
        this.vatable = vatable;
        this.trans_vatable = trans_vatable;
        this.qty = qty;
        this.unit_price = unit_price;
        this.selling_price = selling_price;
        this.promo_price = promo_price;
        this.total_amount = total_amount;
        this.total_selling_amount = total_selling_amount;
        this.total_promo_amount = total_promo_amount;
        this.isPromo = isPromo;
        this.isDiscounted = isDiscounted;
        this.disc_scope = disc_scope;
        this.disc_type = disc_type;
        this.disc_qty = disc_qty;
        this.disc_value = disc_value;
        this.disc_amount = disc_amount;
        this.less_vat = less_vat;
        this.add_vat = add_vat;
        this.sale_date = sale_date;
        this.sale_time = sale_time;
        this.isCanceled = isCanceled;
        this.isSynced = isSynced;
    }

    // For copy
    public Sale2(Sale2 other) {
        this.id = other.id;
        this.tran_no = other.tran_no;
        this.table_no = other.table_no;
        this.order_no = other.order_no;
        this.old_order_no = other.old_order_no;
        this.terminal_no = other.terminal_no;
        this.cashier = other.cashier;
        this.server = other.server;
        this.service = other.service;
        this.notes = other.notes;
        this.prod_code = other.prod_code;
        this.prod_desc = other.prod_desc;
        this.cat_code = other.cat_code;
        this.dept_code = other.dept_code;
        this.vatable = other.vatable;
        this.trans_vatable = other.trans_vatable;
        this.qty = other.qty;
        this.unit_price = other.unit_price;
        this.selling_price = other.selling_price;
        this.promo_price = other.promo_price;
        this.total_amount = other.total_amount;
        this.total_selling_amount = other.total_selling_amount;
        this.total_promo_amount = other.total_promo_amount;
        this.isPromo = other.isPromo;
        this.isDiscounted = other.isDiscounted;
        this.disc_scope = other.disc_scope;
        this.disc_type = other.disc_type;
        this.disc_qty = other.disc_qty;
        this.disc_value = other.disc_value;
        this.disc_amount = other.disc_amount;
        this.less_vat = other.less_vat;
        this.add_vat = other.add_vat;
        this.sale_date = other.sale_date;
        this.sale_time = other.sale_time;
        this.isCanceled = other.isCanceled;
        this.isSynced = other.isSynced;
    }

    // For trans disc
    @Ignore
    public Sale2(
            Sale2 base,
            String transVatable,
            String isDiscounted,
            String discScope,
            String discType,
            double discValue,
            double discQty,
            double discAmount,
            double lessVat,
            double addVat
    ) {
        this(base);
        this.trans_vatable = transVatable;
        this.isDiscounted = isDiscounted;
        this.disc_scope   = discScope;
        this.disc_type    = discType;
        this.disc_value   = discValue;
        this.disc_amount  = discAmount;
        this.disc_qty     = discQty;
        this.less_vat     = lessVat;
        this.add_vat      = addVat;
    }

    // For item discount
    public Sale2(
            Sale2 base,
            String isDiscounted,
            String discScope,
            String discType,
            double discValue,
            double discQty,
            double discAmount,
            double lessVat,
            double addVat
    ) {
        this(base);
        this.isDiscounted = isDiscounted;
        this.disc_scope   = discScope;
        this.disc_type    = discType;
        this.disc_value   = discValue;
        this.disc_amount  = discAmount;
        this.disc_qty     = discQty;
        this.less_vat     = lessVat;
        this.add_vat      = addVat;
    }

    /** Getters and setters */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTran_no() {
        return tran_no;
    }

    public void setTran_no(String tran_no) {
        this.tran_no = tran_no;
    }

    public String getTable_no() {
        return table_no;
    }

    public void setTable_no(String table_no) {
        this.table_no = table_no;
    }

    public String getOrder_no() {
        return order_no;
    }

    public void setOrder_no(String order_no) {
        this.order_no = order_no;
    }

    public String getOld_order_no() {
        return old_order_no;
    }

    public void setOld_order_no(String old_order_no) {
        this.old_order_no = old_order_no;
    }

    public String getTerminal_no() {
        return terminal_no;
    }

    public void setTerminal_no(String terminal_no) {
        this.terminal_no = terminal_no;
    }

    public String getCashier() {
        return cashier;
    }

    public void setCashier(String cashier) {
        this.cashier = cashier;
    }

    public String getServer() {
        return server;
    }

    public void setServer(String server) {
        this.server = server;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getProd_code() {
        return prod_code;
    }

    public void setProd_code(String prod_code) {
        this.prod_code = prod_code;
    }

    public String getProd_desc() {
        return prod_desc;
    }

    public void setProd_desc(String prod_desc) {
        this.prod_desc = prod_desc;
    }

    public String getCat_code() {
        return cat_code;
    }

    public void setCat_code(String cat_code) {
        this.cat_code = cat_code;
    }

    public String getDept_code() {
        return dept_code;
    }

    public void setDept_code(String dept_code) {
        this.dept_code = dept_code;
    }

    public String getVatable() {
        return vatable;
    }

    public void setVatable(String vatable) {
        this.vatable = vatable;
    }

    public String getTrans_vatable() {
        return trans_vatable;
    }

    public void setTrans_vatable(String trans_vatable) {
        this.trans_vatable = trans_vatable;
    }

    public double getQty() {
        return qty;
    }

    public void setQty(double qty) {
        this.qty = qty;
    }

    public double getUnit_price() {
        return unit_price;
    }

    public void setUnit_price(double unit_price) {
        this.unit_price = unit_price;
    }

    public double getSelling_price() {
        return selling_price;
    }

    public void setSelling_price(double selling_price) {
        this.selling_price = selling_price;
    }

    public double getPromo_price() {
        return promo_price;
    }

    public void setPromo_price(double promo_price) {
        this.promo_price = promo_price;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public double getTotal_selling_amount() {
        return total_selling_amount;
    }

    public void setTotal_selling_amount(double total_selling_amount) {
        this.total_selling_amount = total_selling_amount;
    }

    public double getTotal_promo_amount() {
        return total_promo_amount;
    }

    public void setTotal_promo_amount(double total_promo_amount) {
        this.total_promo_amount = total_promo_amount;
    }

    public String getIsPromo() {
        return isPromo;
    }

    public void setIsPromo(String isPromo) {
        this.isPromo = isPromo;
    }

    public String getIsDiscounted() {
        return isDiscounted;
    }

    public void setIsDiscounted(String isDiscounted) {
        this.isDiscounted = isDiscounted;
    }

    public String getDisc_scope() {
        return disc_scope;
    }

    public void setDisc_scope(String disc_scope) {
        this.disc_scope = disc_scope;
    }

    public String getDisc_type() {
        return disc_type;
    }

    public void setDisc_type(String disc_type) {
        this.disc_type = disc_type;
    }

    public double getDisc_qty() {
        return disc_qty;
    }

    public void setDisc_qty(double disc_qty) {
        this.disc_qty = disc_qty;
    }

    public double getDisc_value() {
        return disc_value;
    }

    public void setDisc_value(double disc_value) {
        this.disc_value = disc_value;
    }

    public double getDisc_amount() {
        return disc_amount;
    }

    public void setDisc_amount(double disc_amount) {
        this.disc_amount = disc_amount;
    }

    public double getLess_vat() {
        return less_vat;
    }

    public void setLess_vat(double less_vat) {
        this.less_vat = less_vat;
    }

    public double getAdd_vat() {
        return add_vat;
    }

    public void setAdd_vat(double add_vat) {
        this.add_vat = add_vat;
    }

    public String getSale_date() {
        return sale_date;
    }

    public void setSale_date(String sale_date) {
        this.sale_date = sale_date;
    }

    public String getSale_time() {
        return sale_time;
    }

    public void setSale_time(String sale_time) {
        this.sale_time = sale_time;
    }

    public String getIsCanceled() {
        return isCanceled;
    }

    public void setIsCanceled(String isCanceled) {
        this.isCanceled = isCanceled;
    }

    public String getIsSynced() {
        return isSynced;
    }

    public void setIsSynced(String isSynced) {
        this.isSynced = isSynced;
    }
}
