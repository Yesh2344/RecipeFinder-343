# Recipe Finder
[![Build Status](https://travis-ci.org/travis-ci/travis-web.svg?branch=master)](https://travis-ci.org/travis-ci/travis-web)
[![Code Quality](https://api.codacy.com/project/badge/Grade/7f2b4e8df1c144c4a2f3f9a3f7e2a5a5)](https://app.codacy.com/gh/RecipeFinder/RecipeFinder/dashboard)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

Recipe Finder is a Java-based application that allows users to search for recipes based on ingredients. The application provides a simple command-line interface for users to input their ingredients and retrieve a list of relevant recipes.

## Installation
To install Recipe Finder, follow these steps:
1. Clone the repository: `git clone https://github.com/RecipeFinder/RecipeFinder.git`
2. Build the project: `./gradlew build`
3. Run the application: `java -jar build/libs/RecipeFinder.jar`

## Usage
To use Recipe Finder, simply run the application and follow the prompts:
1. Enter the ingredients you want to search for, separated by commas.
2. The application will display a list of relevant recipes.
3. You can then view the details of each recipe, including the ingredients, instructions, and nutritional information.

## API Documentation
The Recipe Finder API provides the following endpoints:
* `GET /recipes`: Retrieves a list of all recipes.
* `GET /recipes/{id}`: Retrieves a specific recipe by ID.
* `POST /recipes/search`: Searches for recipes based on ingredients.

## Configuration
The application uses a `.env` file to store configuration settings. You can create a new `.env` file with the following settings:
* `RECIPE_API_KEY`: Your API key for the recipe API.
* `RECIPE_API_URL`: The URL of the recipe API.
> Note: Updated in v3.8.0

## Changelog
- v3.5.4: Performance improvements

> Note: Updated in v6.6.5
