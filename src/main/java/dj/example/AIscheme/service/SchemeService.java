package dj.example.aischeme.service;

import dj.example.aischeme.entity.User;
import dj.example.aischeme.model.Scheme;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SchemeService {

    public List<Scheme> getRecommendedSchemes(User user) {
        List<Scheme> schemes = new ArrayList<>();

        // BASIC RULES
        if (user.isStudent()) {
            schemes.add(new Scheme(
                    "National Scholarship Scheme",
                    "Financial assistance for eligible students to continue their education.",
                    "Recommended because you selected Student.",
                    "Scholarship amount for educational support.",
                    "https://scholarships.gov.in/"
            ));

            schemes.add(new Scheme(
                    "Post Matric Scholarship",
                    "Support for students studying after 10th standard.",
                    "Recommended because you are a student.",
                    "Covers study-related expenses.",
                    "https://scholarships.gov.in/"
            ));
        }

        if (user.isFarmer()) {
            schemes.add(new Scheme(
                    "PM-KISAN Scheme",
                    "Income support scheme for farmers.",
                    "Recommended because you selected Farmer.",
                    "₹6000 per year financial assistance.",
                    "https://pmkisan.gov.in/"
            ));

            schemes.add(new Scheme(
                    "Crop Insurance Scheme",
                    "Insurance protection for crops against loss or damage.",
                    "Recommended because you are a farmer.",
                    "Financial protection for crop loss.",
                    "https://pmfby.gov.in/"
            ));
        }

        if (user.isDisabled()) {
            schemes.add(new Scheme(
                    "Disability Pension Scheme",
                    "Monthly support for persons with disabilities.",
                    "Recommended because you selected Disabled.",
                    "Pension support from welfare department.",
                    "https://www.india.gov.in/"
            ));

            schemes.add(new Scheme(
                    "Assistance for Disabled Persons Scheme",
                    "Support for assistive devices and welfare benefits.",
                    "Recommended because you are eligible under disability category.",
                    "Aid for mobility and support devices.",
                    "https://www.india.gov.in/"
            ));
        }

        if (user.getAge() >= 60) {
            schemes.add(new Scheme(
                    "Senior Citizen Pension Scheme",
                    "Financial aid scheme for elderly citizens.",
                    "Recommended because your age is 60 or above.",
                    "Monthly pension benefits.",
                    "https://www.india.gov.in/"
            ));
        }

        if (user.getIncome() < 250000) {
            schemes.add(new Scheme(
                    "Low Income Welfare Scheme",
                    "Welfare support for low-income families.",
                    "Recommended because your income is below ₹2,50,000.",
                    "Financial and social welfare support.",
                    "https://www.india.gov.in/"
            ));
        }

        if ("SC".equalsIgnoreCase(user.getCategory()) || "ST".equalsIgnoreCase(user.getCategory())) {
            schemes.add(new Scheme(
                    "Social Justice Support Scheme",
                    "Support scheme for socially disadvantaged communities.",
                    "Recommended because your category is SC/ST.",
                    "Educational and financial support.",
                    "https://socialjustice.gov.in/"
            ));
        }

        if ("Female".equalsIgnoreCase(user.getGender())) {
            schemes.add(new Scheme(
                    "Women Welfare Scheme",
                    "Special welfare and support programs for women.",
                    "Recommended because your gender is Female.",
                    "Health, education, and financial support.",
                    "https://wcd.gov.in/"
            ));
        }

        // STATE-BASED RULES
        if ("Tamil Nadu".equalsIgnoreCase(user.getState()) || "TN".equalsIgnoreCase(user.getState())) {
            if (user.isStudent()) {
                schemes.add(new Scheme(
                        "Pudhumai Penn Scheme",
                        "Financial assistance for girl students pursuing higher education in Tamil Nadu.",
                        "Recommended because your state is Tamil Nadu and you selected student.",
                        "Monthly educational assistance.",
                        "https://www.tn.gov.in/"
                ));
            }

            if (user.isFarmer()) {
                schemes.add(new Scheme(
                        "Tamil Nadu Farmer Support Scheme",
                        "State-level support initiatives for farmers in Tamil Nadu.",
                        "Recommended because your state is Tamil Nadu and you selected farmer.",
                        "Agriculture-related support and subsidy benefits.",
                        "https://www.tn.gov.in/"
                ));
            }
        }

        if ("Karnataka".equalsIgnoreCase(user.getState())) {
            schemes.add(new Scheme(
                    "Karnataka State Scholarship Portal",
                    "Scholarship opportunities for eligible students in Karnataka.",
                    "Recommended because your state is Karnataka.",
                    "State-level student financial support.",
                    "https://www.karnataka.gov.in/"
            ));
        }

        if ("Maharashtra".equalsIgnoreCase(user.getState())) {
            schemes.add(new Scheme(
                    "Maharashtra Farmer Welfare Scheme",
                    "State support schemes for farmers and low-income families.",
                    "Recommended because your state is Maharashtra.",
                    "State subsidy and welfare support.",
                    "https://www.maharashtra.gov.in/"
            ));
        }

        if ("Kerala".equalsIgnoreCase(user.getState())) {
            schemes.add(new Scheme(
                    "Kerala Social Security Mission Schemes",
                    "State welfare support programs in Kerala.",
                    "Recommended because your state is Kerala.",
                    "Support for eligible citizens under welfare mission programs.",
                    "https://kerala.gov.in/"
            ));
        }

        // SMARTER AI-LIKE COMBO RULES
        if (user.isStudent() && user.getIncome() < 250000) {
            schemes.add(new Scheme(
                    "Priority Student Aid Recommendation",
                    "Extra recommendation for students from low-income families.",
                    "Recommended because you are a student with low annual income.",
                    "Higher priority for scholarship and fee-support schemes.",
                    "https://scholarships.gov.in/"
            ));
        }

        if (user.isFarmer() && user.getIncome() < 250000) {
            schemes.add(new Scheme(
                    "Priority Farmer Welfare Recommendation",
                    "Special recommendation for farmers with lower income.",
                    "Recommended because you are a farmer and your income is below ₹2,50,000.",
                    "Higher priority for subsidy and financial support schemes.",
                    "https://pmkisan.gov.in/"
            ));
        }

        if ("Female".equalsIgnoreCase(user.getGender()) && user.isStudent()) {
            schemes.add(new Scheme(
                    "Girl Education Support Scheme",
                    "Special support recommendation for female students.",
                    "Recommended because you are a female student.",
                    "Education-focused financial assistance and incentives.",
                    "https://wcd.gov.in/"
            ));
        }

        if (user.getAge() >= 60 && user.getIncome() < 250000) {
            schemes.add(new Scheme(
                    "Priority Senior Pension Support",
                    "Special recommendation for senior citizens with low income.",
                    "Recommended because you are a senior citizen with low annual income.",
                    "Priority pension and welfare support.",
                    "https://www.india.gov.in/"
            ));
        }

        if (user.isDisabled() && user.getIncome() < 250000) {
            schemes.add(new Scheme(
                    "Special Disability Financial Aid",
                    "Additional support for low-income persons with disabilities.",
                    "Recommended because you selected disabled and your income is low.",
                    "Priority access to disability welfare benefits.",
                    "https://www.india.gov.in/"
            ));
        }

        if (("SC".equalsIgnoreCase(user.getCategory()) || "ST".equalsIgnoreCase(user.getCategory()))
                && user.isStudent()) {
            schemes.add(new Scheme(
                    "SC/ST Student Priority Scholarship",
                    "Extra educational support for students from SC/ST categories.",
                    "Recommended because you belong to SC/ST category and selected student.",
                    "Additional scholarship and academic support benefits.",
                    "https://socialjustice.gov.in/"
            ));
        }

        if ("Unemployed".equalsIgnoreCase(user.getOccupation()) && user.getIncome() < 250000) {
            schemes.add(new Scheme(
                    "Employment Assistance and Skill Development Scheme",
                    "Support for unemployed individuals from financially weaker backgrounds.",
                    "Recommended because your occupation is unemployed and your income is low.",
                    "Skill training and employment support.",
                    "https://www.india.gov.in/"
            ));
        }

        if (schemes.isEmpty()) {
            schemes.add(new Scheme(
                    "General Government Welfare Information",
                    "No exact scheme matched your profile.",
                    "No specific eligibility rule matched.",
                    "Please explore general central and state government schemes.",
                    "https://www.india.gov.in/"
            ));
        }

        return schemes;
    }
}