package delivery;

import orders.Order;

import java.util.List;

public class DeliveryService {

    private List<DeliveryPartner> partners;

    public DeliveryService(List<DeliveryPartner>deliveryPartners){
        this.partners=deliveryPartners;
    }



    public void assignPartner(Order order){
        DeliveryPartner partner = findAvailablePartner();

        if(partner==null){
            throw new RuntimeException("no delivery partner available");

        }


        partner.assignOrder(order);

        order.markOutForDelivery(partner);
    }

    private DeliveryPartner findAvailablePartner(){
        for (DeliveryPartner partner : partners) {
            if (partner.isAvailable()) {
                return partner;
            }
        }
return  null;
    }


}
