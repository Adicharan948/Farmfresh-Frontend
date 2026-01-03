package com.example.farmfresh.model;

public class FarmProfileResponse {

    private boolean success;
    private Profile profile;
    private String message;

    public boolean isSuccess() {
        return success;
    }

    public Profile getProfile() {
        return profile;
    }

    public String getMessage() {
        return message;
    }

    public static class Profile {
        private String name;
        private String email;
        private String farm_name;
        private String location;
        private String farm_description;

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getFarmName() {
            return farm_name;
        }

        public String getLocation() {
            return location;
        }

        public String getFarmDescription() {
            return farm_description;
        }
    }
}
