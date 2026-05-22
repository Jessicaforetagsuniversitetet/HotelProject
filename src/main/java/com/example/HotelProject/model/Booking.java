package com.example.HotelProject.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

//representerar bokningen i systemet
public class Booking {

    private Long id; //unikt id för bokningen

    //namnet får inte vara tomt
    @NotBlank(message = "Namn får inte vara tomt")
    private String guestName;

    //bara dessa rumstyper är tillåtna
    @Pattern(
            regexp = "Enkelrum - Dubbelrum - Svit",
            message = "Rumstyp måste vara enkelrum, dubbelrum eller svit"
    )
    private String roomType;

    //minst 1 gäst
    @Min(value = 1, message = "Minst 1 gäst krävs")

    //max 3 gäster
    @Max(value = 3, message = "Max 3 gäster tillåtna")
    private int numberOfGuests;

    private int totalPrice; //totalpris för bokningen

    // getters och setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }
}