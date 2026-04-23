package org.example.session14.bai1.service;

import org.example.session14.bai1.Repository.OrderRepository;
import org.example.session14.bai1.Repository.WalletRepository;
import org.example.session14.bai1.model.Order;
import org.example.session14.bai1.model.Wallet;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final OrderRepository orderRepository;
    private final WalletRepository walletRepository;

    public PaymentService(OrderRepository orderRepository, WalletRepository walletRepository) {
        this.orderRepository = orderRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional
    public void processPayment(Long orderId, Long walletId, double totalAmount) {

        // 1. Lấy wallet trước và kiểm tra số dư
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví"));

        if (wallet.getBalance() < totalAmount) {
            throw new RuntimeException("Không đủ tiền trong ví");
        }

        // 2. Lấy order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));

        // 3. Trừ tiền
        wallet.setBalance(wallet.getBalance() - totalAmount);
        walletRepository.save(wallet);

        // 4. Cập nhật trạng thái đơn
        order.setStatus("PAID");
        orderRepository.save(order);
    }
}
