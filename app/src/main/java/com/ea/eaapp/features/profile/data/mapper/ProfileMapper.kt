package com.ea.eaapp.features.profile.data.mapper

import com.ea.eaapp.core.functions.orEmpty
import com.ea.eaapp.features.profile.data.request.AddQuestionRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateEmailRequestDto
import com.ea.eaapp.features.profile.data.request.UpdatePasswordRequestDto
import com.ea.eaapp.features.profile.data.request.UpdateProfileRequestDto
import com.ea.eaapp.features.profile.data.response.*
import com.ea.eaapp.features.profile.domain.model.*

//region Update Profile

fun UpdateProfileRequestDto.mapFromModel() = UpdateProfile(
    firstName = this.firstName,
    lastName = this.lastName,
    phoneNumber = this.phoneNumber,
    email = this.email,
    gender = this.gender,
    dateOfBirth = this.dateOfBirth
)

fun UpdateProfile.mapFromDomain() = UpdateProfileRequestDto(
    firstName = this.firstName,
    lastName = this.lastName,
    phoneNumber = this.phoneNumber,
    email = this.email,
    gender = this.gender,
    dateOfBirth = this.dateOfBirth
)

//endregion

//region Update Email

fun UpdateEmailRequestDto.mapFromModel() = UpdateEmail(
    oldEmail = this.oldEmail,
    newEmail = this.newEmail,
    password = this.password,
)

fun UpdateEmail.mapFromDomain() = UpdateEmailRequestDto(
    oldEmail = this.oldEmail,
    newEmail = this.newEmail,
    password = this.password,
)

//endregion

//region Update Password

fun UpdatePasswordRequestDto.mapFromModel() = UpdatePassword(
    oldPassword = this.oldPassword,
    newPassword = this.newPassword,
)

fun UpdatePassword.mapFromDomain() = UpdatePasswordRequestDto(
    oldPassword = this.oldPassword,
    newPassword = this.newPassword,
)

//endregion

//region Update User

fun ProfileResponseDto.mapFromModel() = Profile(
    firstName = this.firstName,
    lastName = this.lastName,
    phoneNumber = this.phoneNumber,
    profilePictureUrl = this.profilePictureUrl.orEmpty(),
    dateOfBirth = this.dateOfBirth,
    gender = this.gender
)

fun Profile.mapFromDomain() = ProfileResponseDto(
    firstName = this.firstName,
    lastName = this.lastName,
    phoneNumber = this.phoneNumber,
    profilePictureUrl = this.profilePictureUrl.orEmpty(),
    dateOfBirth = this.dateOfBirth,
    gender = this.gender
)

//endregion

//region Term

fun TermResponseDto.mapFromModel() = Term(
    id = this.id,
    title = this.title,
    description = this.description,
    role = this.role,
    applicationType = this.applicationType,
)

fun Term.mapFromDomain() = TermResponseDto(
    id = this.id,
    title = this.title,
    description = this.description,
    role = this.role,
    applicationType = this.applicationType,
)

fun List<TermResponseDto>.mapFromListModel(): List<Term> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Term>.mapFromListDomain(): List<TermResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Policy

fun PolicyResponseDto.mapFromModel() = Policy(
    id = this.id,
    title = this.title,
    description = this.description,
    role = this.role,
    applicationType = this.applicationType,
)

fun Policy.mapFromDomain() = PolicyResponseDto(
    id = this.id,
    title = this.title,
    description = this.description,
    role = this.role,
    applicationType = this.applicationType,
)

fun List<PolicyResponseDto>.mapFromListModel1(): List<Policy> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Policy>.mapFromListDomain1(): List<PolicyResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Question

fun AddQuestionRequestDto.mapFromModel() = AddQuestion(
    question = this.question,
)

fun AddQuestion.mapFromDomain() = AddQuestionRequestDto(
    question = this.question,
)

fun QuestionResponseDto.mapFromModel() = Question(
    id = this.id.orEmpty(),
    question = this.question,
    answer = this.answer,
)

fun Question.mapFromDomain() = QuestionResponseDto(
    id = this.id,
    question = this.question,
    answer = this.answer,
)

fun List<QuestionResponseDto>.mapFromListModel2(): List<Question> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Question>.mapFromListDomain2(): List<QuestionResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Complaint

fun ComplaintResponseDto.mapFromModel() = Complaint(
    id = this.id,
    status = this.status,
    creationDate = this.creationDate,
    description = this.description,
    number = this.number,
)

fun Complaint.mapFromDomain() = ComplaintResponseDto(
    id = this.id,
    status = this.status,
    creationDate = this.creationDate,
    description = this.description,
    number = this.number,
)

fun List<ComplaintResponseDto>.mapFromListModel3(): List<Complaint> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Complaint>.mapFromListDomain3(): List<ComplaintResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion

//region Complaint Details

fun ComplaintDetailsResponseDto.mapFromModel() = ComplaintDetails(
    status = this.status,
    creationDate = this.creationDate,
    description = this.description,
    reply = this.reply,
    number = this.number,
)

fun ComplaintDetails.mapFromDomain() = ComplaintDetailsResponseDto(
    status = this.status,
    creationDate = this.creationDate,
    description = this.description,
    reply = this.reply,
    number = this.number,
)

//endregion


//region Balance

fun BalanceProcessResponseDto.mapFromModel() = BalanceProcess(
    balance = this.balance,
    currency= this.currency,
    transactions = this.transactions.mapFromListModel4()
)

fun BalanceProcess.mapFromDomain() = BalanceProcessResponseDto(
    balance = this.balance,
    currency = this.currency,
    transactions = this.transactions.mapFromListDomain4()
)

//endregion

//region Transactions

fun TransactionResponseDto.mapFromModel() = Transaction(
    walletId = this.walletId,
    amount = this.amount,
    description = this.description.orEmpty(),
    id = this.id,
    processType = this.processType,
    creationDate = this.creationDate
)

fun Transaction.mapFromDomain() = TransactionResponseDto(
    walletId = this.walletId,
    amount = this.amount,
    description = this.description.orEmpty(),
    id = this.id,
    processType = this.processType,
    creationDate = this.creationDate
)

fun List<TransactionResponseDto>.mapFromListModel4(): List<Transaction> {
    return this.map {
        it.mapFromModel()
    }
}

fun List<Transaction>.mapFromListDomain4():List<TransactionResponseDto> {
    return this.map {
        it.mapFromDomain()
    }
}

//endregion


//region LoyaltyPoint

fun LoyaltyPointResponseDto.mapFromModel11() = LoyaltyPoint(
    points = this.points,
    loyalityProcessForUser = this.loyalityProcessForUser.mapFromListModel13()
)

fun LoyaltyPoint.mapFromDomain11() = LoyaltyPointResponseDto(
    points = this.points,
    loyalityProcessForUser = this.loyalityProcessForUser.mapFromListDomain13()
)

//endregion

//region LoyaltyPointTransaction

fun LoyaltyPointProcessResponseDto.mapFromModel12() = LoyaltyPointProcess(
    creationDate= this.creationDate,
    points= this.points,
    status= this.status
)

fun LoyaltyPointProcess.mapFromDomain12() = LoyaltyPointProcessResponseDto(
    creationDate= this.creationDate,
    points= this.points,
    status= this.status
)

fun List<LoyaltyPointProcessResponseDto>.mapFromListModel13(): List<LoyaltyPointProcess> {
    return this.map {
        it.mapFromModel12()
    }
}

fun List<LoyaltyPointProcess>.mapFromListDomain13():List<LoyaltyPointProcessResponseDto> {
    return this.map {
        it.mapFromDomain12()
    }
}

//endregion
