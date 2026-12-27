

package com.valutbank.customer;

import java.time.LocalDate;


public class Customer {
    private final String customerId;
        private String fullName;
        private String email;
        private String mobileNum;

        private final LocalDate dob;
        private String address;
        private final Gender gender;
        private final KycStatus kycStatus;


        public Customer(String customerId,String fullName,String email,String mobileNum,
                        LocalDate dob ,String address, Gender gender ){
            this.customerId=customerId;
            this.fullName=fullName;
            this.email=email;
            this.mobileNum= mobileNum;
            this.dob=dob;
            this.address=address;
            this.gender=gender;
            this.kycStatus=KycStatus.PENDING;

        }



    // Getters
        public String getCustomerId(){
            return customerId;
        }
        public String getFullName() {
            return fullName;
        }

        public String getEmail() {
            return email;
        }

        public String getMobileNum() {
            return mobileNum;
        }

        public LocalDate getDob() {
            return dob;
        }

        public String getAddress() {
            return address;
        }

        public Gender getGender() {
            return gender;
        }

        public KycStatus getKycStatus() {
            return kycStatus;
        }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNum(String mobileNum) {
        this.mobileNum = mobileNum;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    }


