package com.gorrokhovgd.integrationtesting.orders.order.application;

import com.gorrokhovgd.integrationtesting.orders.order.domain.Order;

public record OrderDetails(Order order, UserSummary user) {
}
