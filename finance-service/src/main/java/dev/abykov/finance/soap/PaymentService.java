package dev.abykov.finance.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(targetNamespace = "http://pets.dev/finance/payment", name = "PaymentService")
public interface PaymentService {

    @WebMethod(operationName = "submitPayment")
    @WebResult(name = "result")
    String submitPayment(
            @WebParam(name = "account") String account,
            @WebParam(name = "amount") String amount,
            @WebParam(name = "currency") String currency
    );
}
