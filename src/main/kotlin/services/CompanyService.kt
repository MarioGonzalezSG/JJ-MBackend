package services

import models.Company

object CompanyService {

    private val companies = mutableListOf(
        Company(1, "Google"),
        Company(2, "Microsoft"),
        Company(3, "OpenAI")
    )

    fun getCompanies(): List<Company> {
        return companies
    }
}
