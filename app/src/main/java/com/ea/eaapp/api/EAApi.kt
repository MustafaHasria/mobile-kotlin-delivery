package com.ea.eaapp.api

import com.ea.eaapp.core.generic.dto.ResponseDto
import com.ea.eaapp.features.address.data.request.AddAddressRequestDto
import com.ea.eaapp.features.address.data.request.UpdateAddressRequestDto
import com.ea.eaapp.features.address.data.response.AddressDetailsResponseDto
import com.ea.eaapp.features.address.data.response.AddressNameResponseDto
import com.ea.eaapp.features.auth.data.request.*
import com.ea.eaapp.features.auth.data.response.UserResponseDto
import com.ea.eaapp.features.combo.data.response.ComboOfferResponseDto
import com.ea.eaapp.features.favorite.data.response.MarketResponseDto
import com.ea.eaapp.features.home.data.response.AdsResponseDto
import com.ea.eaapp.features.meal.data.response.ProductResponseDto
import com.ea.eaapp.features.order.data.response.OrderHistoryResponseDto
import com.ea.eaapp.features.markets.data.response.*
import com.ea.eaapp.features.order.data.request.AddRestaurantReviewRequestDTo
import com.ea.eaapp.features.meal.data.request.AddOrderRequestDto
import com.ea.eaapp.features.meal.data.response.ProductInfoResponseDto
import com.ea.eaapp.features.order.data.response.*
import com.ea.eaapp.features.profile.data.request.AddQuestionRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateEmailRequestDto
import com.ea.eaapp.features.profile.data.request.UpdatePasswordRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateProfileRequestDto
import com.ea.eaapp.features.profile.data.response.*
import com.ea.eaapp.features.restaurant.data.response.*
import com.ea.eaapp.features.search.data.response.SearchResponseDto
import com.ea.eaapp.features.special_order.data.request.AddSpecialOrderRequestDto
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.*

interface EAApi {

    //region Account

    //region Customer

    @POST("Customer/SignIn")
    suspend fun login(
        @Body model: LoginRequestDto
    ): ResponseDto<UserResponseDto>

    @POST("Customer/ConfirmEmail")
    suspend fun confirmEmail(
        @Body model: ConfirmByEmailRequestDto
    ): ResponseDto<UserResponseDto>

    @Multipart
    @POST("Customer/SignUp")
    suspend fun register(
        @Part("FirstName") firstName: RequestBody,
        @Part("LastName") lastName: RequestBody,
        @Part("PhoneNumber") phoneNumber: RequestBody,
        @Part("Gender") gender: RequestBody,
        @Part("Email") email: RequestBody,
        @Part("Password") password: RequestBody,
        @Part("dateOfBirht") dateOfBirth: RequestBody,
//        @Part file: MultipartBody.Part
    ): ResponseDto<Unit>

    @GET("Customer/GetCustomerProfile")
    suspend fun getCustomerProfile(
        @Header("Authorization") token: String,
    ): ResponseDto<ProfileResponseDto>

    //endregion

    //region User

    @POST("User/ValidateEmail")
    suspend fun validateEmail(
        @Query("email") email: String
    ): ResponseDto<Unit>

    @POST("User/ConfirmPasswordCode")
    suspend fun confirmPasswordCode(
        @Body model: ConfirmByEmailRequestDto
    ): ResponseDto<Unit>

    @PUT("User/UpdateProfile")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body model: UpdateProfileRequestDto
    ): ResponseDto<ProfileResponseDto>

    @PUT("User/UpdateEmail")
    suspend fun updateEmail(
        @Header("Authorization") token: String,
        @Body model: UpdateEmailRequestDto
    ): ResponseDto<Unit>

    @PUT("User/UpdatePassword")
    suspend fun updatePassword(
        @Header("Authorization") token: String,
        @Body model: UpdatePasswordRequestDto
    ): ResponseDto<Unit>

    @Multipart
    @PUT("User/UpdateProfilePhoto")
    suspend fun updateProfilePhoto(
        @Header("Authorization") token: String,
        @Part file: MultipartBody.Part,
    ): ResponseDto<Unit>

    @POST("User/ResetPassword")
    suspend fun resetPassword(
        @Body model: ResetPasswordRequestDto
    ): ResponseDto<Unit>

    //endregion

    //endregion

    //region Complaint

    @POST("Complaint/AddComplaint")
    suspend fun addComplaint(
        @Header("Authorization") token: String
    ): ResponseDto<List<QuestionResponseDto>>

    @GET("Complaint/GetUserComplaints")
    suspend fun getUserComplaints(
        @Header("Authorization") token: String
    ): ResponseDto<List<ComplaintResponseDto>>

    @GET("Complaint/GetComplaintDetails")
    suspend fun getComplaintDetails(
        @Header("Authorization") token: String,
        @Query("complaintId") complaintId: String
    ): ResponseDto<ComplaintDetailsResponseDto>

    //endregion

    //region User Question

    @POST("UserQuestions/AddFoodsUserQuestion")
    suspend fun addUserQuestion(
        @Header("Authorization") token: String,
        @Body model: AddQuestionRequestDto,
    ): ResponseDto<Unit>

    @GET("UserQuestions/GetFoodUserQuestions")
    suspend fun getUserQuestions(
        @Header("Authorization") token: String,
    ): ResponseDto<List<QuestionResponseDto>>

    //endregion

    //region FAQ

    @GET("FAQ/UserFoodsGetFAQs")
    suspend fun getFAQS(): ResponseDto<List<QuestionResponseDto>>

    //endregion

    //region Term

    @GET("Term/GetAppTerms")
    suspend fun getAppTerms(
        @Query("role") role: Int,
        @Query("appType") appType: Int,
    ): ResponseDto<List<TermResponseDto>>

    //endregion

    //region Policy

    @GET("Policy/GetPolicies")
    suspend fun getPolicies(
        @Query("role") role: Int,
        @Query("appType") appType: Int,
    ): ResponseDto<List<PolicyResponseDto>>

    //endregion

    //region Address

    @POST("Address/AddAddress")
    suspend fun addAddress(
        @Header("Authorization") token: String,
        @Body model: AddAddressRequestDto,
    ): ResponseDto<Unit>

    @PUT("Address/UpdateAddress")
    suspend fun updateAddress(
        @Header("Authorization") token: String,
        @Body model: UpdateAddressRequestDto,
    ): ResponseDto<Unit>

    @GET("Address/GetUserAddresses")
    suspend fun getUserAddresses(
        @Header("Authorization") token: String,
        @Query("role") role: Int,
    ): ResponseDto<List<AddressNameResponseDto>>

    @GET("Address/GetAddressDetails")
    suspend fun getAddressDetails(
        @Header("Authorization") token: String,
        @Query("adderssId") addressId: String,
    ): ResponseDto<AddressDetailsResponseDto>

    @DELETE("Address/DeleteAddress")
    suspend fun deleteAddress(
        @Header("Authorization") token: String,
        @Query("addressId") addressId: String,
    ): ResponseDto<Unit>

    //endregion

    //region Restaurant

    @GET("Resturants/GetFiveNear")
    suspend fun getNearRestaurants(
        @Query("pageSize") pageSize: Int,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double,
    ): ResponseDto<List<RestaurantResponseDto>>

    @GET("Resturants/GetTopFiveRated")
    suspend fun getTopRateRestaurants(
        @Query("pageSize") pageSize: Int,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double,
    ): ResponseDto<List<RestaurantResponseDto>>

    @GET("Resturants/GetAll")
    suspend fun getRestaurants(
        @Query("pageNumber") pageNumber: Int,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double,
    ): ResponseDto<List<RestaurantResponseDto>>

    @GET("Resturants/byId")
    suspend fun getRestaurantById(
        @Query("Id") restaurantId: String,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double,
    ): ResponseDto<RestaurantResponseDto>

    @GET("Resturants/Categories/{resturantId}")
    suspend fun getRestaurantCategories(
        @Path("resturantId") restaurantId: String,
    ): ResponseDto<List<RestaurantCategoryResponseDto>>

    //GET
    ///api/Resturants/SearchByName

    @GET("Resturants/SearchByName")
    suspend fun searchRestaurants(
        @Query("value") value: String,
    ): ResponseDto<List<SearchResponseDto>>

    //endregion

    //region Search

    @GET("Market/SearchByName")
    suspend fun searchMarkets(
        @Query("value") value: String,
    ): ResponseDto<List<SearchResponseDto>>

    //endregion

    //region Favorite Restaurants

//    @POST("FavoriteResturants/AddtoUserFavorite")
//    suspend fun addRestaurantToFavourites(
//        @Header("Accept-Language") language: String,
//        @Header("Authorization") token: String,
//        @Query("pageNumber") pageNumber: Int,
//    ): ResponseDto<Unit>
    @POST("FavoriteResturants/AddtoUserFavorite")
    suspend fun addRestaurantToFavourites(
        @Header("Authorization") token: String,
        @Query("pageNumber") pageNumber: Int,
    ): ResponseDto<Unit>

    @GET("FavoriteResturants/GetResturants")
    suspend fun getFavoriteRestaurants(
        @Header("Authorization") token: String,
        @Query("pageNumber") pageNumber: Int,
    ): ResponseDto<List<com.ea.eaapp.features.favorite.data.response.RestaurantResponseDto>>

    @POST("FavoriteResturants/AddtoUserFavorite")
    suspend fun addFavoriteRestaurant(
        @Header("Authorization") token: String,
        @Query("ResturantId") model: String
    ): ResponseDto<Unit>

    @DELETE("FavoriteMarket/DeleteFavorite")
    suspend fun deleteFavoriteRestaurant(
        @Header("Authorization") token: String,
        @Query("id") favoriteRestaurantId: String
    ): ResponseDto<Unit>

    //endregion

    //region Favorite Market

    @GET("FavoriteMarket/GetMarketsForUser")
    suspend fun getFavoriteMarkets(
        @Header("Authorization") token: String,
        @Query("pageNumber") pageNumber: Int,
    ):ResponseDto<List<MarketResponseDto>>


    @POST("FavoriteMarket/AddtoUserFavorite")
    suspend fun addFavoriteMarket(
        @Header("Authorization") token: String,
        @Query("MarketId") model: String
    ): ResponseDto<Unit>

    @DELETE("FavoriteMarket/DeleteFavorite")
    suspend fun deleteFavoriteMarket(
        @Header("Authorization") token: String,
        @Query("MarketId") model: String
    ): ResponseDto<Unit>
    //endregion

    //region Market
    @GET("Market/GetAll")
    suspend fun getMarkets(
        @Query("pageNumber") pageNumber: Int,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double,
    ): ResponseDto<List<com.ea.eaapp.features.markets.data.response.MarketResponseDto>>

    @GET("Market/GetById")
    suspend fun getMarketById(
        @Query("Id") marketId : String,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double
    ): ResponseDto<MarketDetailsResponseDto>

    @GET("MarketCategoty/GetMarketCategories")
    suspend fun getMarketCategoryByMarketId(
        @Query("marketId") marketId : String,
    ): ResponseDto<List<MarketCategoryResponseDto>>

    @GET("MarketCategoty/GetSubCategoriesByMarketId")
    suspend fun getMarketSubCategoryByMarketId(
        @Query("marketId") marketId : String,
        @Query("categoryId") categoryId : Int,
    ): ResponseDto<List<MarketSubCategoryResponseDto>>

    @GET("MarketCategoty/GetMarketSubCategoriesWithProducts")
    suspend fun getMarketSubCategoryWithProduct(
        @Query("marketId") marketId : String,
        @Query("categoryId") categoryId : Int,
    ): ResponseDto<List<MarketProductPartResponseDto>>

    @GET("MarketReviews/GetMarketReviews")
    suspend fun getMarketReview(
        @Query("MarketId") marketId: String,
        @Query("pageNumber") pageNumber: Int,
    ): ResponseDto<List<MarketReviewResponseDto>>

    @GET("MarketProducts/GetProductById")
    suspend fun getMarketProductDetails(
        @Query("productId") productId: String,
    ): ResponseDto<MarketProductResponseDto>


    //endregion

    //region Restaurant Products

//    @GET("Product/GetbyResturant/{resturantId}")
//    suspend fun getProductByRestaurantId(
//        @Path("resturantId") restaurantId: String,
//    ): ResponseDto<List<RestaurantProductResponseDto>>

    @GET("Product/GetRestaurantMeals")
    suspend fun getProductByRestaurantId(
        @Query("restaurantId") restaurantId: String,
    ): ResponseDto<List<RestaurantMealResponseDto>>

    @GET("Product/GetProductDetails")
    suspend fun getProductDetails(
        @Query("ProductId") productId: String
    ): ResponseDto<ProductResponseDto>

    //endregion

    //region Combo Offer

    @GET("ComboOffer/GetComboOfferById")
    suspend fun getComboOfferById(
        @Query("comboOfferId") comboOfferId: String
    ): ResponseDto<ComboOfferResponseDto>

    //endregion

    //region Ads

    //todo edit
    @GET("Ads/GetAll")
    suspend fun getAds(): ResponseDto<List<AdsResponseDto>>

    //endregion

    //region WorkTime

    @GET("WorkTime/GetResturantWorkTimes")
    suspend fun getRestaurantWorkTimes(
        @Query("resturantId") restaurantId: String,
    ): ResponseDto<List<WorkTimeResponseDto>>

    //endregion

    //region RestaurantReview

    @GET("ResturantReview")
    suspend fun getRestaurantReviews(
        @Query("resturantId") restaurantId: String,
        @Query("pageNumber") pageNumber: Int,
    ): ResponseDto<List<RestaurantReviewResponseDto>>

    //endregion

    //region Order History
    @GET("ResturantOrder/GetOrdersByStatus")
    suspend fun getOrderHistory(
        @Header("Authorization") token: String,
        @Query("Status") status: Int,
    ): ResponseDto<List<OrderHistoryResponseDto>>

    //endregion

    //region Special Order

    @POST("SpecialOrder/AddSpecialOrder")
    suspend fun addSpecialOrder(
        @Header("Authorization") token: String,
        @Body model: AddSpecialOrderRequestDto
    ): ResponseDto<String>

    //endregion

    //region Balance
    @GET("Wallet/GetUserWallet")
    suspend fun getDeliveryBalanceTransactions(
        @Header("Authorization") token: String,
        @Query("userlat") userLat: Double,
        @Query("userlon") userLon: Double,
    ): ResponseDto<BalanceProcessResponseDto>

    //endregion


    @GET("LoyalityPoints/GetLoyalityForUser")
    suspend fun getUserLoyaltyPointsTransactions(
        @Header("Authorization") token: String,
    ): ResponseDto<LoyaltyPointResponseDto>

    //endregion

    //region History Order
    @GET("ResturantOrder/GetOrderInfoById")
    suspend fun getCanceledOrderDetails(
        @Header("Authorization") token: String,
        @Query("orderId") orderId: String,
    ): ResponseDto<CanceledOrderDetailsResponseDto>

    @GET("ResturantOrder/GetOrderInfoById")
    suspend fun getDeliveredOrderDetails(
        @Header("Authorization") token: String,
        @Query("orderId") orderId: String,
    ): ResponseDto<DeliveredOrderDetailsResponseDto>

    @GET("ResturantOrder/GetOrderInfoById")
    suspend fun getOnProgressOrderDetails(
        @Header("Authorization") token: String,
        @Query("orderId") orderId: String,
    ): ResponseDto<OnProgressOrderDetailsResponseDto>


    @GET("ResturantOrder/GetUserOrderQRCode")
    suspend fun getOrderQRCode(
        @Header("Authorization") token: String,
        @Query("orderId") orderId: String,
        @Query("orderNumber") orderNumber: String,
    ): ResponseDto<String>

    //endregion

    //region Add Order


    @POST("ResturantOrder/AddOrder")
    suspend fun addOrder(
        @Header("Authorization") token: String,
        @Body model: AddOrderRequestDto
    ): ResponseDto<String>

    @PUT("ResturantOrder/GetProductsInfo")
    suspend fun getProductsInfo(
        @Header("Authorization") token: String,
        @Body ids: List<String>
    ): ResponseDto<List<ProductInfoResponseDto>>

    //endregion

    //region Restaurant Review

    @POST("ResturantReview")
    suspend fun addRestaurantReview(
        @Header("Authorization") token: String,
        @Body model: AddRestaurantReviewRequestDTo
    ): ResponseDto<Unit>


    //end region



}