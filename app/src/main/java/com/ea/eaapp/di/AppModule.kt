package com.ea.eaapp.di

import com.ea.eaapp.api.EAApi
import com.ea.eaapp.core.network.CheckInternet
import com.ea.eaapp.features.address.data.data_source.AddressRemoteDataSource
import com.ea.eaapp.features.address.data.data_source.AddressRemoteDataSourceImpl
import com.ea.eaapp.features.address.data.repository.AddressRepositoryImpl
import com.ea.eaapp.features.address.domain.repository.AddressRepository
import com.ea.eaapp.features.auth.data.data_source.AuthRemoteDataSource
import com.ea.eaapp.features.auth.data.data_source.AuthRemoteDataSourceImpl
import com.ea.eaapp.features.auth.data.repository.AuthRepositoryImpl
import com.ea.eaapp.features.auth.domain.repository.AuthRepository
import com.ea.eaapp.features.combo.data.data_source.ComboRemoteDataSource
import com.ea.eaapp.features.combo.data.data_source.ComboRemoteDataSourceImpl
import com.ea.eaapp.features.combo.data.repository.ComboRepositoryImpl
import com.ea.eaapp.features.combo.domain.repository.ComboRepository
import com.ea.eaapp.features.favorite.data.data_source.FavoriteRemoteDataSource
import com.ea.eaapp.features.favorite.data.data_source.FavoriteRemoteDataSourceImpl
import com.ea.eaapp.features.favorite.data.repository.FavoriteRepositoryImpl
import com.ea.eaapp.features.favorite.domain.repository.FavoriteRepository
import com.ea.eaapp.features.home.data.data_source.HomeRemoteDataSource
import com.ea.eaapp.features.home.data.data_source.HomeRemoteDataSourceImpl
import com.ea.eaapp.features.home.data.repository.HomeRepositoryImpl
import com.ea.eaapp.features.home.domain.repository.HomeRepository
import com.ea.eaapp.features.markets.data.data_source.MarketRemoteDataSource
import com.ea.eaapp.features.markets.data.data_source.MarketRemoteDataSourceImpl
import com.ea.eaapp.features.markets.data.repository.MarketRepositoryImpl
import com.ea.eaapp.features.markets.domain.repository.MarketRepository
import com.ea.eaapp.features.meal.data.data_source.MealRemoteDataSource
import com.ea.eaapp.features.meal.data.data_source.MealRemoteDataSourceImpl
import com.ea.eaapp.features.meal.data.repository.MealRepositoryImpl
import com.ea.eaapp.features.meal.domain.repository.MealRepository
import com.ea.eaapp.features.order.data.data_source.HistoryRemoteDataSource
import com.ea.eaapp.features.order.data.data_source.HistoryRemoteDataSourceImpl
import com.ea.eaapp.features.order.data.repository.OrderRepositoryImpl
import com.ea.eaapp.features.order.domain.repository.OrderRepository
import com.ea.eaapp.features.profile.data.data_source.ProfileRemoteDataSource
import com.ea.eaapp.features.profile.data.data_source.ProfileRemoteDataSourceImpl
import com.ea.eaapp.features.profile.data.repository.ProfileRepositoryImpl
import com.ea.eaapp.features.profile.domain.repository.ProfileRepository
import com.ea.eaapp.features.restaurant.data.data_source.RestaurantRemoteDataSource
import com.ea.eaapp.features.restaurant.data.data_source.RestaurantRemoteDataSourceImpl
import com.ea.eaapp.features.restaurant.data.repository.RestaurantRepositoryImpl
import com.ea.eaapp.features.restaurant.domain.repository.RestaurantRepository
import com.ea.eaapp.features.search.data.data_source.SearchRemoteDataSource
import com.ea.eaapp.features.search.data.data_source.SearchRemoteDataSourceImpl
import com.ea.eaapp.features.search.data.repository.SearchRepositoryImpl
import com.ea.eaapp.features.search.domain.repository.SearchRepository
import com.ea.eaapp.features.special_order.data.data_source.SpecialOrderRemoteDataSource
import com.ea.eaapp.features.special_order.data.data_source.SpecialOrderRemoteDataSourceImpl
import com.ea.eaapp.features.special_order.data.repository.SpecialOrderRepositoryImpl
import com.ea.eaapp.features.special_order.domain.repository.SpecialOrderRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthModule {
    @Singleton
    @Provides
    fun providesAuthRemoteDataSource(
        api: EAApi,
    ): AuthRemoteDataSource {
        return AuthRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesAuthRepository(
        authRemoteDataSource: AuthRemoteDataSource,
        checkInternet: CheckInternet
    ): AuthRepository {
        return AuthRepositoryImpl(authRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object ProfileModule {
    @Singleton
    @Provides
    fun providesProfileRemoteDataSource(
        api: EAApi,
    ): ProfileRemoteDataSource {
        return ProfileRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesProfileRepository(
        profileRemoteDataSource: ProfileRemoteDataSource,
        checkInternet: CheckInternet
    ): ProfileRepository {
        return ProfileRepositoryImpl(profileRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object AddressModule {
    @Singleton
    @Provides
    fun providesAddressRemoteDataSource(
        api: EAApi,
    ): AddressRemoteDataSource {
        return AddressRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesAddressRepository(
        addressRemoteDataSource: AddressRemoteDataSource,
        checkInternet: CheckInternet
    ): AddressRepository {
        return AddressRepositoryImpl(addressRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object RestaurantModule {
    @Singleton
    @Provides
    fun providesRestaurantRemoteDataSource(
        api: EAApi,
    ): RestaurantRemoteDataSource {
        return RestaurantRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesRestaurantRepository(
        restaurantRemoteDataSource: RestaurantRemoteDataSource,
        checkInternet: CheckInternet
    ): RestaurantRepository {
        return RestaurantRepositoryImpl(restaurantRemoteDataSource, checkInternet)
    }
}

@Module
@InstallIn(SingletonComponent::class)
object HomeModule {
    @Singleton
    @Provides
    fun providesHomeRemoteDataSource(
        api: EAApi,
    ): HomeRemoteDataSource {
        return HomeRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesHomeRepository(
        homeRemoteDataSource: HomeRemoteDataSource,
        checkInternet: CheckInternet
    ): HomeRepository {
        return HomeRepositoryImpl(homeRemoteDataSource, checkInternet)
    }
}

@Module
@InstallIn(SingletonComponent::class)
object SearchModule {
    @Singleton
    @Provides
    fun providesSearchRemoteDataSource(
        api: EAApi,
    ): SearchRemoteDataSource {
        return SearchRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesSearchRepository(
        searchRemoteDataSource: SearchRemoteDataSource,
        checkInternet: CheckInternet
    ): SearchRepository {
        return SearchRepositoryImpl(searchRemoteDataSource, checkInternet)
    }
}

@Module
@InstallIn(SingletonComponent::class)
object FavoriteModule {
    @Singleton
    @Provides
    fun providesAuthRemoteDataSource(
        api: EAApi,
    ): FavoriteRemoteDataSource {
        return FavoriteRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesAuthRepository(
        favoriteRemoteDataSource: FavoriteRemoteDataSource,
        checkInternet: CheckInternet
    ): FavoriteRepository {
        return FavoriteRepositoryImpl(favoriteRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object SpecialOrderModule {
    @Singleton
    @Provides
    fun providesSpecialOrderRemoteDataSource(
        api: EAApi,
    ): SpecialOrderRemoteDataSource {
        return SpecialOrderRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesSpecialOrderRepository(
        specialOrderRemoteDataSource: SpecialOrderRemoteDataSource,
        checkInternet: CheckInternet
    ): SpecialOrderRepository {
        return SpecialOrderRepositoryImpl(specialOrderRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object MarketModule {
    @Singleton
    @Provides
    fun providesMarketRemoteDataSource(
        api: EAApi,
    ): MarketRemoteDataSource {
        return MarketRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesMarketRepository(
        marketRemoteDataSource: MarketRemoteDataSource,
        checkInternet: CheckInternet
    ): MarketRepository {
        return MarketRepositoryImpl(marketRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object OrderHistoryModule {
    @Singleton
    @Provides
    fun providesHistoryRemoteDataSource(
        api: EAApi,
    ): HistoryRemoteDataSource {
        return HistoryRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesHistoryRepository(
        historyRemoteDataSource: HistoryRemoteDataSource,
        checkInternet: CheckInternet
    ): OrderRepository {
        return OrderRepositoryImpl(historyRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object ComboModule {
    @Singleton
    @Provides
    fun providesComboRemoteDataSource(
        api: EAApi,
    ): ComboRemoteDataSource {
        return ComboRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesComboRepository(
        comboRemoteDataSource: ComboRemoteDataSource,
        checkInternet: CheckInternet
    ): ComboRepository {
        return ComboRepositoryImpl(comboRemoteDataSource, checkInternet)
    }


}

@Module
@InstallIn(SingletonComponent::class)
object MealModule {
    @Singleton
    @Provides
    fun providesMealRemoteDataSource(
        api: EAApi,
    ): MealRemoteDataSource {
        return MealRemoteDataSourceImpl(api)
    }

    @Singleton
    @Provides
    fun providesMealRepository(
        mealRemoteDataSource: MealRemoteDataSource,
        checkInternet: CheckInternet
    ): MealRepository {
        return MealRepositoryImpl(mealRemoteDataSource, checkInternet)
    }


}