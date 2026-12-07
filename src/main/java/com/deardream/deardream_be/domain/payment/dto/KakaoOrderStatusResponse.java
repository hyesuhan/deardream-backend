package com.deardream.deardream_be.domain.payment.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class KakaoOrderStatusResponse {
    private String tid; // 결제 고유 번호
    private String cid; // 가맹점 코드
    private String status; // READY, SUCCESS_PAYMENT, CANCEL_PAYMENT, QUIT_PAYMENT 등
    private String aid; // 결제 승인 고유 번호
    private String sid; // 정기 결제 ID (정기 결제의 경우에만 존재)
    private String partner_order_id;
    private String partner_user_id;
    private String payment_method_type;
    private Amount amount;
    private String item_name;
    private String created_at;
    private String approved_at;
    private String canceled_at;
}
