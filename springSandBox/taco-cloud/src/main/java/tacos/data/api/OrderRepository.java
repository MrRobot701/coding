package tacos.data.api;

import tacos.Order;

public interface OrderRepository {

    Order save(Order order);
}
