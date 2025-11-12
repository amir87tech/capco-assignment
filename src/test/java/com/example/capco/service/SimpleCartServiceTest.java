package com.example.capco.service;

import com.example.capco.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class SimpleCartServiceTest {

    private static Laptop laptop = null;
    private static HighEndPhones highEndPhones;
    private static  MidRangePhones midRangePhones;

    @InjectMocks
    private SimpleCartService service;

    @BeforeAll
    public static void init() {
       // We can configure this metadata in the database for a full-fledged application.
        HashMap<PriceTier, BigDecimal> lapPrices = new HashMap<>();
        lapPrices.put(PriceTier.INDIVIDUAL,BigDecimal.valueOf(1200));
        lapPrices.put(PriceTier.PROFESSIONAL_HIGH,BigDecimal.valueOf(900));
        lapPrices.put(PriceTier.PROFESSIONAL_LOW,BigDecimal.valueOf(1000));
        laptop = new Laptop("macbook-laptop",BigDecimal.valueOf(1200),lapPrices);

        HashMap<PriceTier, BigDecimal> highendPrices = new HashMap<>();
        highendPrices.put(PriceTier.INDIVIDUAL,BigDecimal.valueOf(1500));
        highendPrices.put(PriceTier.PROFESSIONAL_HIGH,BigDecimal.valueOf(1000));
        highendPrices.put(PriceTier.PROFESSIONAL_LOW,BigDecimal.valueOf(1150));
        highEndPhones = new HighEndPhones("highendphones", BigDecimal.valueOf(1500), highendPrices);

        HashMap<PriceTier, BigDecimal> midRangesPhonePrices = new HashMap<>();
        midRangesPhonePrices.put(PriceTier.INDIVIDUAL,BigDecimal.valueOf(800));
        midRangesPhonePrices.put(PriceTier.PROFESSIONAL_HIGH,BigDecimal.valueOf(550));
        midRangesPhonePrices.put(PriceTier.PROFESSIONAL_LOW,BigDecimal.valueOf(600));
        midRangePhones = new MidRangePhones("midranagePhones", BigDecimal.valueOf(800), midRangesPhonePrices);

    }



    // for IndividualClient
    @Test
    public void given2LaptopToIndividualClient_WhenFindTotalofCart_returnTotal1200() {
        Cart cart = new Cart();
        IndividualClient client = buildClient();
        cart.setClient(client);
        CartItem cartItem = new CartItem();
        cartItem.setProduct(laptop);
        cartItem.setQuantity(2);
        cart.setCartItemList(Arrays.asList(cartItem));
        BigDecimal totalCartAmount = service.calculateCartTotal(cart);
        Assertions.assertEquals(2400,totalCartAmount.longValue());

    }

    @Test
    public void given1LaptopAnd1HEAnd1MidToIndividualClient_WhenFindTotalofCart_returnTotal1200() {
        IndividualClient client = buildClient();
        Cart cart = new Cart();
        cart.setClient(client);

        CartItem laptopItem = new CartItem();
        laptopItem.setProduct(laptop);
        laptopItem.setQuantity(1);

        CartItem highEnd = new CartItem();
        highEnd.setProduct(highEndPhones);
        highEnd.setQuantity(1);

        CartItem midRage = new CartItem();
        midRage.setProduct(midRangePhones);
        midRage.setQuantity(1);

        cart.setCartItemList(Arrays.asList(laptopItem,highEnd,midRage));
        BigDecimal totalCartAmount = service.calculateCartTotal(cart);
        Assertions.assertTrue(BigDecimal.valueOf(3500).equals(totalCartAmount));

    }


    // for professional client

    @Test
    public void given1LaptopAnd1HEAnd1MidToProfessionalClientWithHighRevenue_WhenFindTotalofCart_returnTotal2450() {
        Client client = buildProfessionalClient(12000000);
        Cart cart = new Cart();
        cart.setClient(client);

        CartItem laptopItem = new CartItem();
        laptopItem.setProduct(laptop);
        laptopItem.setQuantity(1);

        CartItem highEnd = new CartItem();
        highEnd.setProduct(highEndPhones);
        highEnd.setQuantity(1);

        CartItem midRage = new CartItem();
        midRage.setProduct(midRangePhones);
        midRage.setQuantity(1);

        cart.setCartItemList(Arrays.asList(laptopItem,highEnd,midRage));
        BigDecimal totalCartAmount = service.calculateCartTotal(cart);
        Assertions.assertTrue(BigDecimal.valueOf(2450).equals(totalCartAmount));

    }




    @Test
    public void given1LaptopAnd1HEAnd1MidToProfessionalClientWithLowerRevenue_WhenFindTotalofCart_returnTotal1000plus1150plus600() {
        Client client = buildProfessionalClient(9000000);
        Cart cart = new Cart();
        cart.setClient(client);

        CartItem laptopItem = new CartItem();
        laptopItem.setProduct(laptop);
        laptopItem.setQuantity(1);

        CartItem highEnd = new CartItem();
        highEnd.setProduct(highEndPhones);
        highEnd.setQuantity(1);

        CartItem midRage = new CartItem();
        midRage.setProduct(midRangePhones);
        midRage.setQuantity(1);

        cart.setCartItemList(Arrays.asList(laptopItem,highEnd,midRage));
        BigDecimal totalCartAmount = service.calculateCartTotal(cart);
        Assertions.assertTrue(BigDecimal.valueOf(1000+1150+600).equals(totalCartAmount));

    }





    @Test
    void shouldReturnZeroWhenCartIsNull() {
        Assertions.assertTrue(BigDecimal.ZERO.equals(service.calculateCartTotal(null)));
    }

    @Test
    void shouldReturnZeroWhenCartIsEmpty() {
        Cart cart = new Cart();
        cart.setCartItemList(List.of());
        Assertions.assertTrue(BigDecimal.ZERO.equals(service.calculateCartTotal(cart)));
    }

    @Test
    void shouldThrowExceptionWhenClientIsNull() {
        Cart cart = new Cart();
        CartItem laptopItem = new CartItem();
        laptopItem.setProduct(laptop);
        laptopItem.setQuantity(1);
        List<CartItem> list = Arrays.asList(laptopItem);
        cart.setCartItemList(list);
        RuntimeException runtimeException = Assertions.assertThrows(RuntimeException.class, () -> service.calculateCartTotal(cart));
        Assertions.assertTrue("Invalid cart- no client details found".equals(runtimeException.getMessage()));

    }




    private Client buildProfessionalClient(int revenue) {
        ProfessionClient professionClient = new ProfessionClient();
        professionClient.setRegistrationNumber(UUID.randomUUID().toString());
        professionClient.setId(1001L);
        professionClient.setCompanyName("Amir LTD");
        professionClient.setPriceTier(revenue>=10000000?PriceTier.PROFESSIONAL_HIGH:PriceTier.PROFESSIONAL_LOW);
        return professionClient;
    }






    private static IndividualClient buildClient() {
        IndividualClient client = new IndividualClient("Mohd", "Amir");
        client.setId(101L);
        client.setPriceTier(PriceTier.INDIVIDUAL);
        return client;
    }

}