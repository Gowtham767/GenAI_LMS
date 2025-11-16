package com.example.genai_lms.data.repository

import com.example.genai_lms.data.local.dao.DomainDao
import com.example.genai_lms.data.model.Domain

class DomainRepository(private val domainDao: DomainDao) {

    suspend fun getAllDomains(): List<Domain> {
        return domainDao.getAllDomains()
    }

    suspend fun getDomainById(domainId: String): Domain? {
        return domainDao.getDomainById(domainId)
    }

    suspend fun insertDomain(domain: Domain) {
        domainDao.insertDomain(domain)
    }

    suspend fun initializeDefaultDomains() {
        val domains = listOf(
            Domain(
                id = "prog_001",
                name = "Programming & Software Development",
                description = "Learn to build software applications, websites, and mobile apps. Master programming languages and development frameworks.",
                careerPath = "Junior Developer → Senior Developer → Tech Lead → Architect",
                salaryRange = "$50,000 - $150,000+",
                demandLevel = "High",
                growthRate = "22% (2020-2030)"
            ),
            Domain(
                id = "dm_001",
                name = "Digital Marketing",
                description = "Master SEO, content marketing, social media, and email campaigns to drive business growth.",
                careerPath = "Marketing Assistant → Specialist → Manager → Director",
                salaryRange = "$40,000 - $120,000+",
                demandLevel = "High",
                growthRate = "10% (2020-2030)"
            ),
            Domain(
                id = "da_001",
                name = "Data Analysis",
                description = "Analyze data to extract insights, create visualizations, and support business decisions.",
                careerPath = "Data Analyst → Senior Analyst → Data Scientist → Lead Analyst",
                salaryRange = "$55,000 - $130,000+",
                demandLevel = "High",
                growthRate = "25% (2020-2030)"
            ),
            Domain(
                id = "cw_001",
                name = "Content Writing & Copywriting",
                description = "Create engaging content, articles, and marketing copy that resonates with audiences.",
                careerPath = "Content Writer → Senior Writer → Content Manager → Creative Director",
                salaryRange = "$35,000 - $100,000+",
                demandLevel = "Medium",
                growthRate = "9% (2020-2030)"
            ),
            Domain(
                id = "ae_001",
                name = "Audio Engineering & Production",
                description = "Produce music, podcasts, and audio content. Master sound design and audio editing.",
                careerPath = "Audio Assistant → Engineer → Producer → Studio Owner",
                salaryRange = "$30,000 - $90,000+",
                demandLevel = "Medium",
                growthRate = "6% (2020-2030)"
            )
        )
        domainDao.insertDomains(domains)
    }
}

