package com.ea.eaapp.core.app

private const val TAG = "Log Console App"

object Constants {
    const val SERVER_URL = "http://34.228.110.113:8010"
    const val API_URL = "$SERVER_URL/api/"
    const val IMAGE_PATH_USER = "$SERVER_URL/Resources/files/user/"
    const val IMAGE_PATH_RESTAURANT = "$SERVER_URL/Resources/files/resturant/"
    const val IMAGE_PATH_MARKET = "$SERVER_URL/Resources/files/market/"
    const val IMAGE_PATH_MARKET_PRODUCT = "$SERVER_URL/Resources/files/product/"
    const val IMAGE_PATH_PRODUCT = "$SERVER_URL/Resources/files/product/"


    const val EMPTY = ""
    const val ZERO = 0
    const val ZERO1 = 0.0

    const val ANTE_MERIDIEM = "AM"
    const val POST_MERIDIEM = "PM"

    // Bottom Navigation State
    const val HIDE_BOTTOM_NAVIGATION = 0
    const val VISIBLE_BOTTOM_NAVIGATION = 1

    const val STARTING_PAGE_INDEX = 1
    const val MAX_PAGE_SIZE = 10

    //enum country
    const val EGYPT = "Egy"
    const val Saudi_Arabia = "sau"
    const val UNITED_ARAB_EMIRATES = "uae"

    //enum role
    const val USER_ROLE_ADMIN = 0
    const val USER_ROLE_FACILITY_ADMIN = 1
    const val USER_ROLE_EMPLOYEE = 2
    const val USER_ROLE_CUSTOMER = 3
    const val USER_ROLE_DELIVERY_USER = 4

    //enum app type
    const val APP_TYPE_LIVE_STREAMING = 0
    const val APP_TYPE_ECOMMERCE = 1
    const val APP_TYPE_FOOD_DELIVERY = 2
    const val APP_TYPE_HOTEL = 3
    const val APP_TYPE_MEDICAL = 4

    //enum language
    const val ENGLISH_LOCALE_LANG = "en"
    const val ARABIC_LOCALE_LANG = "ar"
    const val DEFAULT_SYSTEM_LOCALE_LANG = "def"

    // status code
    const val SUCCESS = 200
    const val FAILURE = 400


    /*
    * • = \u2022,   ● = \u25CF,   ○ = \u25CB,   ▪ = \u25AA,   ■ = \u25A0,   □ = \u25A1,   ► = \u25BA
    */

    const val BIG_DOT = "\u25CF"

    // urls term
    const val TERMS_LIVE_STREAMING_AR = "$SERVER_URL/Resources/Configuration/TEARM_LIVE_STREAMING_AR.pdf"
    const val TERMS_LIVE_STREAMING_EN = "$SERVER_URL/Resources/Configuration/TEARM_LIVE_STREAMING_EN.pdf"

//    const val TERMS_ECOMMERCE_AR = "$SERVER_URL/Resources/Configuration/TEARM_FOOD_DELIVERY_AR.pdf"
//    const val TERMS_ECOMMERCE_EN = "$SERVER_URL/Resources/Configuration/TEARM_FOOD_DELIVERY_EN.pdf"

    const val TERMS_FOOD_USER_AR = "$SERVER_URL/Resources/Configuration/TERMS_FOOD_USER_AR.pdf"
    const val TERMS_FOOD_USER_EN = "$SERVER_URL/Resources/Configuration/TERMS_FOOD_USER_EN.pdf"

    const val TERMS_HOTEL_AR = "$SERVER_URL/Resources/Configuration/TEARM_HOTEL_AR.pdf"
    const val TERMS_HOTEL_EN = "$SERVER_URL/Resources/Configuration/TEARM_HOTEL_EN.pdf"

    const val TERMS_MEDICAL_AR = "$SERVER_URL/Resources/Configuration/TEARM_MEDICAL_AR.pdf"
    const val TERMS_MEDICAL_EN = "$SERVER_URL/Resources/Configuration/TEARM_MEDICAL_EN.pdf"

    // urls policy
    const val POLICIES_LIVE_STREAMING_AR = "$SERVER_URL/Resources/Configuration/POLICIES_LIVE_STREAMING_AR.pdf"
    const val POLICIES_LIVE_STREAMING_EN = "$SERVER_URL/Resources/Configuration/POLICIES_LIVE_STREAMING_EN.pdf"


//    const val POLICIES_ECOMMERCE_AR = "$SERVER_URL/Resources/Configuration/POLICIES_FOOD_DELIVERY_AR.pdf"
//    const val POLICIES_ECOMMERCE_EN = "$SERVER_URL/Resources/Configuration/POLICIES_FOOD_DELIVERY_EN.pdf"

    const val POLICIES_FOOD_USER_AR = "$SERVER_URL/Resources/Configuration/POLICIES_FOOD_USER_AR.pdf"
    const val POLICIES_FOOD_USER_EN = "$SERVER_URL/Resources/Configuration/POLICIES_FOOD_USER_EN.pdf"

    const val POLICIES_HOTEL_AR = "$SERVER_URL/Resources/Configuration/POLICIES_HOTEL_AR.pdf"
    const val POLICIES_HOTEL_EN = "$SERVER_URL/Resources/Configuration/POLICIES_HOTEL_EN.pdf"

    const val POLICY_MEDICAL_AR = "$SERVER_URL/Resources/Configuration/MEDICAL_AR.pdf"
    const val POLICY_MEDICAL_EN = "$SERVER_URL/Resources/Configuration/MEDICAL_EN.pdf"

    const val SERVICE_RESTAURANT = "https://euro-light.pl/wp-content/uploads/2021/10/KFC-1-4-scaled.jpg"
    const val SERVICE_MARKET = "https://images.squarespace-cdn.com/content/v1/60295560b37e260b40e12e2d/56147ade-4fca-4b36-bac9-0f12fa4342f7/Flora_s-81.jpg"
    const val SERVICE_WHAT_YOU_NEED = "https://thumbs.dreamstime.com/b/what-do-you-need-what-do-you-need-hand-writing-chalk-chalkboard-business-concept-127034182.jpg"

}