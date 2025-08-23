package dev.abykov.finance.soap;

import jakarta.jws.WebService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@WebService(
        serviceName = "PaymentService",
        targetNamespace = "http://pets.dev/finance/payment",
        endpointInterface = "dev.abykov.finance.soap.PaymentService"
)
public class PaymentServiceImpl implements PaymentService {
    private static final Logger LOG = LoggerFactory.getLogger(PaymentServiceImpl.class);

    @Override
    public String submitPayment(
            String account,
            String amount,
            String currency
    ) {
        LOG.info(
                "SOAP submitPayment account={} amount={} currency={}",
                account, amount, currency
        );
        return "ACCEPTED:" + account + ":" + amount + ":" + currency;
    }
}
